package com.kendaraan.rental_service1.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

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
import com.kendaraan.rental_service1.model.ModelPelanggan;
import com.kendaraan.rental_service1.model.ModelPenyewaan;
import com.kendaraan.rental_service1.repository.RepositoryKendaraan;
import com.kendaraan.rental_service1.repository.RepositoryPelanggan;
import com.kendaraan.rental_service1.repository.RepositoryPenyewaan;

@RestController
@RequestMapping(path = "/penyewaan")

public class ControllerPenyewaan {

    // =========================================
    // Repository
    // =========================================

    @Autowired
    private RepositoryPenyewaan rp;

    @Autowired
    private RepositoryPelanggan rpl;

    @Autowired
    private RepositoryKendaraan rk;

    // =========================================
    // DASHBOARD
    // =========================================

    @GetMapping(path = "/dashboard")

    public Object getDashboard() {

        Map<String, Object> obj =
                new HashMap<>();

        obj.put("Status",
                "Aplikasi Berjalan");

        obj.put("Aplikasi",
                "Data Penyewaan Kendaraan");

        obj.put("Total Penyewaan",
                rp.count());

        return obj;
    }

    // =========================================
    // GET ALL
    // =========================================

    @GetMapping(path = "/getall")

    public Iterable<ModelPenyewaan>
    getAllPenyewaan() {

        return rp.findAll();
    }

    // =========================================
    // ADD 1
    // =========================================

    @PostMapping(path = "/add")

    public Object addPenyewaan(

            @RequestParam Integer idPelanggan,

            @RequestParam Integer idKendaraan,

            @RequestParam String tanggalSewa,

            @RequestParam String tanggalKembali,

            @RequestParam Double totalBayar,

            @RequestParam Double denda,

            @RequestParam String status) {

        try {

            // Cari pelanggan
            Optional<ModelPelanggan> pelanggan =
                    rpl.findById(idPelanggan);

            // Cari kendaraan
            Optional<ModelKendaraan> kendaraan =
                    rk.findById(idKendaraan);

            // DEBUG
            System.out.println(
                    "PELANGGAN ADA = "
                    + pelanggan.isPresent());

            System.out.println(
                    "KENDARAAN ADA = "
                    + kendaraan.isPresent());

            // Cek pelanggan
            if (!pelanggan.isPresent()) {

                return "Pelanggan tidak ditemukan";
            }

            // Cek kendaraan
            if (!kendaraan.isPresent()) {

                return "Kendaraan tidak ditemukan";
            }

            // Object penyewaan
            ModelPenyewaan mp =
                    new ModelPenyewaan();

            // Set pelanggan
            mp.setPelanggan(
                    pelanggan.get());

            // Set kendaraan
            mp.setKendaraan(
                    kendaraan.get());

            // Set tanggal sewa
            mp.setTanggalSewa(
                    tanggalSewa);

            // Set tanggal kembali
            mp.setTanggalKembali(
                    tanggalKembali);

            // Set total bayar
            mp.setTotalBayar(
                    totalBayar);

            // Set denda
            mp.setDenda(
                    denda);

            // Set status
            mp.setStatus(
                    status);

            // Simpan database
            rp.save(mp);

            return "Data penyewaan berhasil disimpan";

        } catch (Exception e) {

            e.printStackTrace();

            return e.getMessage();
        }
    }

    // =========================================
    // ADD 2 JSON
    // =========================================

    @PostMapping(path = "/add2")

    public Object addPenyewaan2(

            @RequestBody
            ModelPenyewaan penyewaan) {

        try {

            // Ambil ID pelanggan
            Integer idPelanggan =
                    penyewaan
                    .getPelanggan()
                    .getId();

            // Ambil ID kendaraan
            Integer idKendaraan =
                    penyewaan
                    .getKendaraan()
                    .getId();

            // Cari pelanggan
            Optional<ModelPelanggan> pelanggan =
                    rpl.findById(idPelanggan);

            // Cari kendaraan
            Optional<ModelKendaraan> kendaraan =
                    rk.findById(idKendaraan);

            // DEBUG
            System.out.println(
                    "PELANGGAN ADA = "
                    + pelanggan.isPresent());

            System.out.println(
                    "KENDARAAN ADA = "
                    + kendaraan.isPresent());

            // Cek pelanggan
            if (!pelanggan.isPresent()) {

                return "Pelanggan tidak ditemukan";
            }

            // Cek kendaraan
            if (!kendaraan.isPresent()) {

                return "Kendaraan tidak ditemukan";
            }

            // Object baru
            ModelPenyewaan mp =
                    new ModelPenyewaan();

            // Set pelanggan
            mp.setPelanggan(
                    pelanggan.get());

            // Set kendaraan
            mp.setKendaraan(
                    kendaraan.get());

            // Set tanggal sewa
            mp.setTanggalSewa(
                    penyewaan
                    .getTanggalSewa());

            // Set tanggal kembali
            mp.setTanggalKembali(
                    penyewaan
                    .getTanggalKembali());

            // Set total bayar
            mp.setTotalBayar(
                    penyewaan
                    .getTotalBayar());

            // Set denda
            mp.setDenda(
                    penyewaan
                    .getDenda());

            // Set status
            mp.setStatus(
                    penyewaan
                    .getStatus());

            // Simpan database
            rp.save(mp);

            return "Data penyewaan berhasil disimpan";

        } catch (Exception e) {

            e.printStackTrace();

            return e.getMessage();
        }
    }

    // =========================================
    // DELETE
    // =========================================

    @DeleteMapping(path = "/delete")

    public boolean deleteById(

            @RequestParam Integer id) {

        // Cek data tersedia
        if (rp.existsById(id)) {

            // Hapus data
            rp.deleteById(id);

            return true;

        } else {

            return false;
        }
    }

    // =========================================
    // UPDATE
    // =========================================

    @PutMapping(path = "/{id}/update")

    public boolean update(

            @PathVariable Integer id,

            @RequestBody
            ModelPenyewaan penyewaan) {

        // Cek data tersedia
        if (rp.existsById(id)) {

            // Set id
            penyewaan.setId(id);

            // Simpan perubahan
            rp.save(penyewaan);

            return true;

        } else {

            return false;
        }
    }

    // =========================================
    // FIND STATUS
    // =========================================

    @PostMapping(path = "/findstatus")

    public List<ModelPenyewaan>
    getByStatus(

            @RequestParam String status) {

        return rp.findByStatus(status);
    }

    // =========================================
    // FIND PELANGGAN
    // =========================================

    @PostMapping(path = "/findpelanggan")

    public List<ModelPenyewaan>
    findPelanggan(

            @RequestParam Integer idPelanggan) {

        return rp.findByPelanggan_Id(
                idPelanggan);
    }
}