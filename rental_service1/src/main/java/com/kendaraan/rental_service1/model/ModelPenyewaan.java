package com.kendaraan.rental_service1.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "penyewaan")

public class ModelPenyewaan {

    // =====================================
    // PRIMARY KEY
    // =====================================

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Integer id;

    // =====================================
    // RELASI PELANGGAN
    // =====================================

    @ManyToOne

    @JoinColumn(name = "id_pelanggan")

    @JsonIgnoreProperties({
            "hibernateLazyInitializer",
            "handler"
    })

    private ModelPelanggan pelanggan;

    // =====================================
    // RELASI KENDARAAN
    // =====================================

    @ManyToOne

    @JoinColumn(name = "id_kendaraan")

    @JsonIgnoreProperties({
            "hibernateLazyInitializer",
            "handler"
    })

    private ModelKendaraan kendaraan;

    // =====================================
    // FIELD
    // =====================================

    private String tanggalSewa;

    private String tanggalKembali;

    private Double totalBayar;

    private Double denda;

    private String status;

    // =====================================
    // GETTER SETTER ID
    // =====================================

    public Integer getId() {

        return id;
    }

    public void setId(Integer id) {

        this.id = id;
    }

    // =====================================
    // GETTER SETTER PELANGGAN
    // =====================================

    public ModelPelanggan getPelanggan() {

        return pelanggan;
    }

    public void setPelanggan(
            ModelPelanggan pelanggan) {

        this.pelanggan = pelanggan;
    }

    // =====================================
    // GETTER SETTER KENDARAAN
    // =====================================

    public ModelKendaraan getKendaraan() {

        return kendaraan;
    }

    public void setKendaraan(
            ModelKendaraan kendaraan) {

        this.kendaraan = kendaraan;
    }

    // =====================================
    // GETTER SETTER TANGGAL SEWA
    // =====================================

    public String getTanggalSewa() {

        return tanggalSewa;
    }

    public void setTanggalSewa(
            String tanggalSewa) {

        this.tanggalSewa = tanggalSewa;
    }

    // =====================================
    // GETTER SETTER TANGGAL KEMBALI
    // =====================================

    public String getTanggalKembali() {

        return tanggalKembali;
    }

    public void setTanggalKembali(
            String tanggalKembali) {

        this.tanggalKembali = tanggalKembali;
    }

    // =====================================
    // GETTER SETTER TOTAL BAYAR
    // =====================================

    public Double getTotalBayar() {

        return totalBayar;
    }

    public void setTotalBayar(
            Double totalBayar) {

        this.totalBayar = totalBayar;
    }

    // =====================================
    // GETTER SETTER DENDA
    // =====================================

    public Double getDenda() {

        return denda;
    }

    public void setDenda(
            Double denda) {

        this.denda = denda;
    }

    // =====================================
    // GETTER SETTER STATUS
    // =====================================

    public String getStatus() {

        return status;
    }

    public void setStatus(
            String status) {

        this.status = status;
    }
}
