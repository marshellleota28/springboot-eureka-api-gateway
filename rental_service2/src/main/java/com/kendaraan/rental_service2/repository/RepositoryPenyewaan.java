package com.kendaraan.rental_service2.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.kendaraan.rental_service2.model.ModelPenyewaan;

// Repository penyewaan MongoDB
public interface RepositoryPenyewaan
        extends MongoRepository<ModelPenyewaan, Integer> {

    // Repository tambahan #1
    // Mencari penyewaan berdasarkan status
    List<ModelPenyewaan> findByStatus(String status);

    // Repository tambahan #2
    // Mencari penyewaan berdasarkan id pelanggan
    List<ModelPenyewaan> findByPelanggan_Id(Integer id);
}
