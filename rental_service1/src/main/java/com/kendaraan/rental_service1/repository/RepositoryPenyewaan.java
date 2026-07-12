package com.kendaraan.rental_service1.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kendaraan.rental_service1.model.ModelPenyewaan;

public interface RepositoryPenyewaan
        extends JpaRepository<ModelPenyewaan, Integer> {

    // Repository tambahan #1
    List<ModelPenyewaan> findByStatus(String status);

    // Repository tambahan #2
    List<ModelPenyewaan> findByPelanggan_Id(Integer id);
}