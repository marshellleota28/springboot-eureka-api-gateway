package com.kendaraan.rental_service1.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kendaraan.rental_service1.model.ModelPelanggan;

public interface RepositoryPelanggan
        extends JpaRepository<ModelPelanggan, Integer> {

    // Repository tambahan #1
    List<ModelPelanggan> findByNamaPelanggan(String namaPelanggan);

    // Repository tambahan #2
    List<ModelPelanggan> findByNoKtp(String noKtp);
}
