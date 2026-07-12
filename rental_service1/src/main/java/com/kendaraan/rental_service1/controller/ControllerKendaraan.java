package com.kendaraan.rental_service1.controller;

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

import com.kendaraan.rental_service1.model.ModelKendaraan;
import com.kendaraan.rental_service1.repository.RepositoryKendaraan;

@RestController
@RequestMapping("/kendaraan")
public class ControllerKendaraan {

    @Autowired
    private RepositoryKendaraan rk;

    // Dashboard
    @GetMapping("/dashboard")
    public Object getDashboard() {
        Map<String, Object> obj = new HashMap<>();
        obj.put("Aplikasi", "Sistem Informasi Rental Kendaraan");
        obj.put("Total Kendaraan", rk.count());
        obj.put("Status", "Aplikasi Berjalan");
        return obj;
    }

    // SELECT
    @GetMapping("/getall")
    public Iterable<ModelKendaraan> getAllKendaraan() {
        return rk.findAll();
    }

    // INSERT (Request Parameter)
    @PostMapping("/add")
    public boolean addKendaraan(
            @RequestParam Integer id,
            @RequestParam String namaKendaraan,
            @RequestParam String merk,
            @RequestParam String platNomor,
            @RequestParam Double hargaSewaPerHari,
            @RequestParam String status) {

        try {
            ModelKendaraan mk = new ModelKendaraan();

            mk.setId(id);
            mk.setNamaKendaraan(namaKendaraan);
            mk.setMerk(merk);
            mk.setPlatNomor(platNomor);
            mk.setHargaSewaPerHari(hargaSewaPerHari);
            mk.setStatus(status);

            rk.save(mk);

            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // INSERT (JSON)
    @PostMapping("/add2")
    public boolean addKendaraan2(@RequestBody ModelKendaraan kendaraan) {
        rk.save(kendaraan);
        return true;
    }

    // UPDATE
    @PutMapping("/{id}/update")
    public boolean update(
            @PathVariable Integer id,
            @RequestBody ModelKendaraan kendaraan) {

        if (rk.existsById(id)) {

            kendaraan.setId(id);
            rk.save(kendaraan);

            return true;
        }

        return false;
    }

    // DELETE
    @DeleteMapping("/delete")
    public boolean deleteById(@RequestParam Integer id) {

        if (rk.existsById(id)) {
            rk.deleteById(id);
            return true;
        }

        return false;
    }

    // Cari berdasarkan Status
    @PostMapping("/findstatus")
    public List<ModelKendaraan> getByStatus(@RequestParam String status) {
        return rk.findByStatus(status);
    }

    // Cari berdasarkan Merk
    @GetMapping("/findmerk")
    public List<ModelKendaraan> getByMerk(@RequestParam String merk) {
        return rk.findByMerk(merk);
    }
}