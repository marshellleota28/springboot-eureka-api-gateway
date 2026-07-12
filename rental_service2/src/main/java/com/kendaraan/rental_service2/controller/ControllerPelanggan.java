package com.kendaraan.rental_service2.controller;


import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.kendaraan.rental_service2.model.ModelPelanggan;
import com.kendaraan.rental_service2.repository.RepositoryPelanggan;

// Menjadikan class sebagai REST API
@RestController

// Route utama endpoint
@RequestMapping(path = "/pelanggan")

public class ControllerPelanggan {

    // Menghubungkan repository
    @Autowired
    private RepositoryPelanggan rp;

    // ==================================================
    // DASHBOARD
    // ==================================================

    // Method GET dashboard
    @GetMapping(path = "/dashboard")

    public Object getDashboard() {

        // Membuat object JSON
        Map<String, Object> obj = new HashMap<>();

        // Menambahkan data dashboard
        obj.put("Status", "Aplikasi Berjalan");

        obj.put("Aplikasi", "Data Pelanggan Rental Kendaraan");

        obj.put("Total Pelanggan", rp.count());

        // Menampilkan JSON
        return obj;
    }

    // ==================================================
    // SELECT DATA
    // ==================================================

    // Method GET semua data pelanggan
    @GetMapping(path = "/getall")

    public Iterable<ModelPelanggan> getAllPelanggan() {

        // Mengambil seluruh data MongoDB
        return rp.findAll();
    }

    // ==================================================
    // INSERT PARAMETER
    // ==================================================

    // Method POST menggunakan parameter
    @PostMapping(path = "/add")

    public boolean addPelanggan(

            @RequestParam Integer id,

            @RequestParam String namaPelanggan,

            @RequestParam String alamat,

            @RequestParam String noTelepon,

            @RequestParam String noKtp) {

        try {

            ModelPelanggan mp = new ModelPelanggan();

            mp.setId(id);

            mp.setNamaPelanggan(namaPelanggan);

            mp.setAlamat(alamat);

            mp.setNoTelepon(noTelepon);

            mp.setNoKtp(noKtp);

            rp.save(mp);

            return true;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }

    // ==================================================
    // INSERT JSON
    // ==================================================

    // Method POST menggunakan JSON
    @PostMapping(path = "/add2")

    public boolean addPelanggan2(

            // Mengambil JSON request body
            @RequestBody ModelPelanggan pelanggan) {

        // Menyimpan data
        rp.save(pelanggan);

        return true;
    }

    // ==================================================
    // DELETE DATA
    // ==================================================

    // Method DELETE berdasarkan id
    @DeleteMapping(path = "/delete")

    public boolean deleteById(

            // Mengambil parameter id
            @RequestParam Integer id) {

        // Mengecek apakah data ada
        if (rp.existsById(id)) {

            // Menghapus data
            rp.deleteById(id);

            return true;

        } else {

            return false;
        }
    }

    // ==================================================
    // UPDATE DATA
    // ==================================================

    // Method UPDATE berdasarkan id
    @PutMapping(path = "/{id}/update")

    public boolean update(

            // Mengambil id dari URL
            @PathVariable Integer id,

            // Mengambil JSON baru
            @RequestBody ModelPelanggan pelanggan) {

        // Mengecek data tersedia
        if (rp.existsById(id)) {

            // Mengatur id
            pelanggan.setId(id);

            // Menyimpan perubahan
            rp.save(pelanggan);

            return true;

        } else {

            return false;
        }
    }

    // ==================================================
    // SEARCH BERDASARKAN NAMA
    // ==================================================

    // Method mencari pelanggan berdasarkan nama
    @PostMapping(path = "/findnama")

    public List<ModelPelanggan> getByNama(

            // Mengambil parameter nama
            @RequestParam String namaPelanggan) {

        // Mencari data berdasarkan nama
        return rp.findByNamaPelanggan(namaPelanggan);
    }

    // ==================================================
    // SEARCH BERDASARKAN KTP
    // ==================================================

    // Method mencari pelanggan berdasarkan KTP
    @PostMapping(path = "/findktp")

    public List<ModelPelanggan> getByNoKtp(

            // Mengambil parameter no ktp
            @RequestParam String noKtp) {

        // Mencari data berdasarkan KTP
        return rp.findByNoKtp(noKtp);
    }
}
