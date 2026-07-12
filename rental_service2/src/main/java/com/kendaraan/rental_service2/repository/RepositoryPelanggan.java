package com.kendaraan.rental_service2.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.kendaraan.rental_service2.model.ModelPelanggan;

// Repository pelanggan MongoDB
public interface RepositoryPelanggan
        extends MongoRepository<ModelPelanggan, Integer> {

    // Repository tambahan #1
    // Mencari pelanggan berdasarkan nama
    List<ModelPelanggan> findByNamaPelanggan(String namaPelanggan);

    // Repository tambahan #2
    // Mencari pelanggan berdasarkan nomor KTP
    List<ModelPelanggan> findByNoKtp(String noKtp);
}