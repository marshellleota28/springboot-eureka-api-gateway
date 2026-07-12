package com.kendaraan.rental_service2.model;

// Annotation MongoDB
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

// Collection MongoDB
@Document(collection = "penyewaan")

public class ModelPenyewaan {

    // Primary key MongoDB
    @Id
    private Integer id;

    // Object pelanggan
    @JsonIgnoreProperties("penyewaan")
    private ModelPelanggan pelanggan;

    // Object kendaraan
    @JsonIgnoreProperties("penyewaan")
    private ModelKendaraan kendaraan;

    // Tanggal sewa
    private String tanggalSewa;

    // Tanggal kembali
    private String tanggalKembali;

    // Total pembayaran
    private Double totalBayar;

    // Denda keterlambatan
    private Double denda;

    // Status penyewaan
    private String status;

    // ==================================================
    // GETTER SETTER ID
    // ==================================================

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    // ==================================================
    // GETTER SETTER PELANGGAN
    // ==================================================

    public ModelPelanggan getPelanggan() {
        return pelanggan;
    }

    public void setPelanggan(ModelPelanggan pelanggan) {
        this.pelanggan = pelanggan;
    }

    // ==================================================
    // GETTER SETTER KENDARAAN
    // ==================================================

    public ModelKendaraan getKendaraan() {
        return kendaraan;
    }

    public void setKendaraan(ModelKendaraan kendaraan) {
        this.kendaraan = kendaraan;
    }

    // ==================================================
    // GETTER SETTER TANGGAL SEWA
    // ==================================================

    public String getTanggalSewa() {
        return tanggalSewa;
    }

    public void setTanggalSewa(String tanggalSewa) {
        this.tanggalSewa = tanggalSewa;
    }

    // ==================================================
    // GETTER SETTER TANGGAL KEMBALI
    // ==================================================

    public String getTanggalKembali() {
        return tanggalKembali;
    }

    public void setTanggalKembali(String tanggalKembali) {
        this.tanggalKembali = tanggalKembali;
    }

    // ==================================================
    // GETTER SETTER TOTAL BAYAR
    // ==================================================

    public Double getTotalBayar() {
        return totalBayar;
    }

    public void setTotalBayar(Double totalBayar) {
        this.totalBayar = totalBayar;
    }

    // ==================================================
    // GETTER SETTER DENDA
    // ==================================================

    public Double getDenda() {
        return denda;
    }

    public void setDenda(Double denda) {
        this.denda = denda;
    }

    // ==================================================
    // GETTER SETTER STATUS
    // ==================================================

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}