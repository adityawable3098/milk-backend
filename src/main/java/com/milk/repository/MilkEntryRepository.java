package com.milk.repository;

import com.milk.entity.MilkEntry;
import com.milk.entity.Farmer;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import jakarta.transaction.Transactional;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface MilkEntryRepository extends JpaRepository<MilkEntry, Integer> {

    // =========================
    // Daily Entries
    // =========================
    List<MilkEntry> findByEntryDate(LocalDate date);

    // =========================
    // Farmer Entries
    // =========================
    List<MilkEntry> findByFarmer(Farmer farmer);

    List<MilkEntry> findByFarmerAndEntryDateBetween(Farmer farmer,
                                                    LocalDate start,
                                                    LocalDate end);

    // =========================
    // Farmer + Date Range
    // =========================
    @Query("""
           SELECT m FROM MilkEntry m
           WHERE m.farmer.farmerId = :farmerId
           AND m.entryDate BETWEEN :start AND :end
           """)
    List<MilkEntry> findByFarmerIdAndDateRange(@Param("farmerId") Integer farmerId,
                                               @Param("start") LocalDate start,
                                               @Param("end") LocalDate end);

    // =========================
    // All Entries for Farmer
    // =========================
    List<MilkEntry> findByFarmerFarmerId(Integer farmerId);

    // =========================
    // Monthly Entries
    // =========================
    @Query("""
           SELECT m FROM MilkEntry m
           WHERE m.farmer.farmerId = :farmerId
           AND FUNCTION('YEAR', m.entryDate) = :year
           AND FUNCTION('MONTH', m.entryDate) = :month
           """)
    List<MilkEntry> findMonthlyMilk(@Param("farmerId") Integer farmerId,
                                    @Param("year") Integer year,
                                    @Param("month") Integer month);

    // =========================
    // Today Milk Total
    // =========================
    @Query("""
           SELECT COALESCE(SUM(m.litres),0)
           FROM MilkEntry m
           WHERE m.entryDate = CURRENT_DATE
           """)
    double getTodayMilk();

    // =========================
    // Delete Milk Entries by Farmer
    // =========================
    @Transactional
    @Modifying
    void deleteByFarmerFarmerId(Integer farmerId);
}