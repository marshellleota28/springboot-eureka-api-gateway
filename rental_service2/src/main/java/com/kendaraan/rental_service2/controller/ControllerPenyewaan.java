package com.kendaraan.rental_service2.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.kendaraan.rental_service2.model.ModelKendaraan;
import com.kendaraan.rental_service2.model.ModelPelanggan;
import com.kendaraan.rental_service2.model.ModelPenyewaan;

import com.kendaraan.rental_service2.repository.RepositoryKendaraan;
import com.kendaraan.rental_service2.repository.RepositoryPelanggan;
import com.kendaraan.rental_service2.repository.RepositoryPenyewaan;

@RestController
@RequestMapping(path = "/penyewaan")

public class ControllerPenyewaan {

    // ==================================================
    // REPOSITORY
    // ==================================================

    @Autowired
    private RepositoryPenyewaan rp;

    @Autowired
    private RepositoryPelanggan rpl;

    @Autowired
    private RepositoryKendaraan rk;

    // ==================================================
    // DASHBOARD
    // ==================================================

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

    // ==================================================
    // GET ALL
    // ==================================================

    @GetMapping(path = "/getall")

    public Iterable<ModelPenyewaan>
    getAllPenyewaan() {

        return rp.findAll();
    }

    // ==================================================
    // INSERT PARAMETER
    // ==================================================

    @PostMapping(path = "/add")

    public Object addPenyewaan(

            @RequestParam Integer id,

            @RequestParam Integer idPelanggan,

            @RequestParam Integer idKendaraan,

            @RequestParam String tanggalSewa,

            @RequestParam String tanggalKembali,

            @RequestParam Double totalBayar,

            @RequestParam Double denda,

            @RequestParam String status) {

        try {

            // Cari pelanggan
            Optional<ModelPelanggan>
                    pelanggan =
                    rpl.findById(idPelanggan);

            // Cari kendaraan
            Optional<ModelKendaraan>
                    kendaraan =
                    rk.findById(idKendaraan);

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

            // Set ID
            mp.setId(id);

            // Set pelanggan lengkap
            mp.setPelanggan(
                    pelanggan.get());

            // Set kendaraan lengkap
            mp.setKendaraan(
                    kendaraan.get());

            // Set tanggal
            mp.setTanggalSewa(
                    tanggalSewa);

            mp.setTanggalKembali(
                    tanggalKembali);

            // Set pembayaran
            mp.setTotalBayar(
                    totalBayar);

            mp.setDenda(
                    denda);

            // Set status
            mp.setStatus(
                    status);

            // Simpan MongoDB
            rp.save(mp);

            return "Data penyewaan berhasil disimpan";

        } catch (Exception e) {

            e.printStackTrace();

            return e.getMessage();
        }
    }

    // ==================================================
    // INSERT JSON
    // ==================================================

    @PostMapping(path = "/add2")

    public boolean addPenyewaan2(

            @RequestBody
            ModelPenyewaan penyewaan) {

        try {

            // Cari pelanggan lengkap
            ModelPelanggan pelanggan =
                    rpl.findById(
                            penyewaan
                                    .getPelanggan()
                                    .getId())
                    .orElse(null);

            // Cari kendaraan lengkap
            ModelKendaraan kendaraan =
                    rk.findById(
                            penyewaan
                                    .getKendaraan()
                                    .getId())
                    .orElse(null);

            // Cek data tersedia
            if (pelanggan == null ||
                    kendaraan == null) {

                return false;
            }

            // Object baru
            ModelPenyewaan mp =
                    new ModelPenyewaan();

            // Set ID manual
            mp.setId(
                    penyewaan.getId());

            // Set pelanggan lengkap
            mp.setPelanggan(
                    pelanggan);

            // Set kendaraan lengkap
            mp.setKendaraan(
                    kendaraan);

            // Set tanggal sewa
            mp.setTanggalSewa(
                    penyewaan.getTanggalSewa());

            // Set tanggal kembali
            mp.setTanggalKembali(
                    penyewaan.getTanggalKembali());

            // Set total bayar
            mp.setTotalBayar(
                    penyewaan.getTotalBayar());

            // Set denda
            mp.setDenda(
                    penyewaan.getDenda());

            // Set status
            mp.setStatus(
                    penyewaan.getStatus());

            // Simpan MongoDB
            rp.save(mp);

            return true;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }

    // ==================================================
    // DELETE
    // ==================================================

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

    // ==================================================
    // UPDATE
    // ==================================================

    @PutMapping(path = "/{id}/update")

    public boolean update(

            @PathVariable Integer id,

            @RequestBody
            ModelPenyewaan penyewaan) {

        // Cek data tersedia
        if (rp.existsById(id)) {

            // Cari pelanggan lengkap
            ModelPelanggan pelanggan =
                    rpl.findById(
                            penyewaan
                                    .getPelanggan()
                                    .getId())
                    .orElse(null);

            // Cari kendaraan lengkap
            ModelKendaraan kendaraan =
                    rk.findById(
                            penyewaan
                                    .getKendaraan()
                                    .getId())
                    .orElse(null);

            // Set ID
            penyewaan.setId(id);

            // Set pelanggan lengkap
            penyewaan.setPelanggan(
                    pelanggan);

            // Set kendaraan lengkap
            penyewaan.setKendaraan(
                    kendaraan);

            // Simpan perubahan
            rp.save(penyewaan);

            return true;

        } else {

            return false;
        }
    }

    // ==================================================
    // FIND STATUS
    // ==================================================

    @PostMapping(path = "/findstatus")

    public List<ModelPenyewaan>
    getByStatus(

            @RequestParam String status) {

        return rp.findByStatus(status);
    }

    // ==================================================
    // FIND PELANGGAN
    // ==================================================

    @PostMapping(path = "/findpelanggan")

    public List<ModelPenyewaan>findPelanggan(

            @RequestParam Integer idPelanggan) {

        return rp.findByPelanggan_Id(idPelanggan);
    }
}