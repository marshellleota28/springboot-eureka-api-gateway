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

import com.kendaraan.rental_service2.model.ModelKendaraan;
import com.kendaraan.rental_service2.repository.RepositoryKendaraan;

@RestController
@RequestMapping("/kendaraan")
public class ControllerKendaraan {

    // Menghubungkan repository ke controller
    @Autowired
    private RepositoryKendaraan rk;

    // DASHBOARD
    // Method GET dashboard
    @GetMapping(path = "/dashboard")

    public Object getDashboard() {

        // Membuat object JSON sementara
        Map<String, Object> obj = new HashMap<>();

        // Menambahkan data ke JSON
        obj.put("Aplikasi", "Sistem Informasi Rental Kendaraan");

        // Menghitung total data kendaraan
        obj.put("Total Kendaraan", rk.count());

        // Menambahkan status aplikasi
        obj.put("Status", "Aplikasi Berjalan");

        // Mengembalikan output JSON
        return obj;
    }

    // SELECT / GET ALL DATA
    // ==================================================

    // Method GET untuk mengambil semua data kendaraan
    @GetMapping(path = "/getall")

    public Iterable<ModelKendaraan> getAllKendaraan() {

        // Mengambil semua data dari MongoDB
        return rk.findAll();
    }

    // ==================================================
    // INSERT DATA MODE 1
    // ==================================================

    // Method POST untuk menambah data menggunakan parameter
    @PostMapping(path = "/add")

    public boolean addKendaraan(

            @RequestParam Integer id,

            // Mengambil parameter dari URL/request
            @RequestParam String namaKendaraan,

            @RequestParam String merk,

            @RequestParam String platNomor,

            @RequestParam Double hargaSewaPerHari,

            @RequestParam String status) {

        // Membuat object kendaraan baru
        ModelKendaraan mk = new ModelKendaraan();
        mk.setId(id);

        // Mengisi data kendaraan
        mk.setNamaKendaraan(namaKendaraan);

        mk.setMerk(merk);

        mk.setPlatNomor(platNomor);

        mk.setHargaSewaPerHari(hargaSewaPerHari);

        mk.setStatus(status);

        // Menyimpan data ke MongoDB
        rk.save(mk);

        return true;
    }

    // ==================================================
    // INSERT DATA MODE 2 JSON
    // ==================================================

    // Method POST menggunakan JSON RequestBody
    @PostMapping(path = "/add2")

    public boolean addKendaraan2(

            // Mengambil data JSON dari body request
            @RequestBody ModelKendaraan kendaraan) {

        // Menyimpan data ke MongoDB
        rk.save(kendaraan);

        return true;
    }

    // ==================================================
    // UPDATE DATA
    // ==================================================

    // Method PUT untuk update data berdasarkan id
    @PutMapping(path = "/{id}/update")

    public boolean update(

            // Mengambil id dari URL
            @PathVariable Integer id,

            // Mengambil data JSON baru
            @RequestBody ModelKendaraan kendaraan) {

        // Mengecek apakah id tersedia
        if (rk.existsById(id)) {

            // Mengatur id kendaraan
            kendaraan.setId(id);

            // Menyimpan perubahan data
            rk.save(kendaraan);

            return true;

        } else {

            return false;
        }
    }

    // ==================================================
    // DELETE DATA
    // ==================================================

    // Method DELETE data berdasarkan id
    @DeleteMapping(path = "/delete")
    public boolean deleteById(

            @RequestParam Integer id) {

        // Mengecek apakah data ada
        if (rk.existsById(id)) {

            // Menghapus data berdasarkan id
            rk.deleteById(id);

            return true;

        } else {

            return false;
        }
    }
    // ==================================================
    // SEARCH BERDASARKAN STATUS
    // ==================================================

    // Method mencari kendaraan berdasarkan status
    @PostMapping(path = "/findstatus")

    public List<ModelKendaraan> getByStatus(

            // Mengambil parameter status
            @RequestParam String status) {

        // Mencari data berdasarkan status
        return rk.findByStatus(status);
    }

    // ==================================================
    // SEARCH BERDASARKAN MERK
    // ==================================================

    // Method mencari kendaraan berdasarkan merk
    @GetMapping(path = "/findmerk")

    public List<ModelKendaraan> getByMerk(

            // Mengambil parameter merk
            @RequestParam String merk) {

        // Mencari data berdasarkan merk
        return rk.findByMerk(merk);
    }
}