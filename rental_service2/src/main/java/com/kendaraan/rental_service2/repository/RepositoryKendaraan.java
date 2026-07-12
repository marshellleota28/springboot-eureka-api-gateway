package com.kendaraan.rental_service2.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.kendaraan.rental_service2.model.ModelKendaraan;

public interface RepositoryKendaraan
        extends MongoRepository<ModelKendaraan, Integer> {

    // Cari berdasarkan status
    List<ModelKendaraan> findByStatus(String status);

    // Cari berdasarkan merk
    List<ModelKendaraan> findByMerk(String merk);

}
