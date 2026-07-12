package com.kendaraan.rental_service1.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kendaraan.rental_service1.model.ModelKendaraan;

public interface RepositoryKendaraan
        extends JpaRepository<ModelKendaraan, Integer> {

    // Repository tambahan #1
    List<ModelKendaraan> findByStatus(String status);

    // Repository tambahan #2
    List<ModelKendaraan> findByMerk(String merk);
}
