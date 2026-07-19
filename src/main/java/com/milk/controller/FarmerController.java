package com.milk.controller;

import com.milk.entity.Farmer;
import com.milk.repository.MilkEntryRepository;
import com.milk.repository.DeductionRepository;
import com.milk.service.FarmerService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/farmers")
@CrossOrigin(origins = {
	    "http://localhost:5173",
	    "https://milk-frontend-chi.vercel.app"
	})
public class FarmerController {

    private final FarmerService farmerService;
    private final MilkEntryRepository milkEntryRepository;
    private final DeductionRepository deductionRepository;

    // Constructor Injection
    public FarmerController(FarmerService farmerService,
                            MilkEntryRepository milkEntryRepository,
                            DeductionRepository deductionRepository) {

        this.farmerService = farmerService;
        this.milkEntryRepository = milkEntryRepository;
        this.deductionRepository = deductionRepository;
    }

    // =========================
    // Get All Farmers
    // =========================
    @GetMapping
    public ResponseEntity<List<Farmer>> getAllFarmers() {

        List<Farmer> farmers = farmerService.findAll();

        return ResponseEntity.ok(farmers);
    }

    // =========================
    // Get Farmer By ID
    // =========================
    @GetMapping("/{id}")
    public ResponseEntity<Farmer> getFarmer(@PathVariable Integer id) {

        return farmerService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // =========================
    // Create Farmer
    // =========================
    @PostMapping
    public ResponseEntity<Farmer> createFarmer(@RequestBody Farmer farmer) {

        Farmer savedFarmer = farmerService.save(farmer);

        return ResponseEntity.ok(savedFarmer);
    }

    // =========================
    // Update Farmer
    // =========================
    @PutMapping("/{id}")
    public ResponseEntity<Farmer> updateFarmer(@PathVariable Integer id,
                                               @RequestBody Farmer updatedFarmer) {

        return farmerService.findById(id)
                .map(existingFarmer -> {

                    existingFarmer.setName(updatedFarmer.getName());
                    existingFarmer.setVillage(updatedFarmer.getVillage());
                    existingFarmer.setPhone(updatedFarmer.getPhone());

                    existingFarmer.setTotalMilk(updatedFarmer.getTotalMilk());
                    existingFarmer.setTotalPrice(updatedFarmer.getTotalPrice());
                    existingFarmer.setDeductions(updatedFarmer.getDeductions());

                    // Auto calculate net payable
                    if (updatedFarmer.getNetPayable() != null) {

                        existingFarmer.setNetPayable(updatedFarmer.getNetPayable());

                    } else {

                        existingFarmer.setNetPayable(
                                existingFarmer.getTotalPrice()
                                        - existingFarmer.getDeductions()
                        );

                    }

                    Farmer saved = farmerService.save(existingFarmer);

                    return ResponseEntity.ok(saved);

                })
                .orElse(ResponseEntity.notFound().build());
    }

    // =========================
    // Delete Farmer
    // =========================
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteFarmer(@PathVariable Integer id) {

        try {

            // 1️⃣ delete deductions first
            deductionRepository.deleteByFarmerFarmerId(id);

            // 2️⃣ delete milk entries
            milkEntryRepository.deleteByFarmerFarmerId(id);

            // 3️⃣ delete farmer
            farmerService.deleteById(id);

            return ResponseEntity.ok("Farmer deleted successfully");

        } catch (Exception e) {

            return ResponseEntity
                    .status(500)
                    .body("Delete failed: " + e.getMessage());
        }
    }
}