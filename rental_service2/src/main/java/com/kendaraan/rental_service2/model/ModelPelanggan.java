package com.kendaraan.rental_service2.model;

// Annotation MongoDB
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

// Menentukan collection MongoDB
@Document(collection = "pelanggan")

public class ModelPelanggan {

    public ModelPelanggan() {
        super();
        //TODO Auto-generated constructor stub
    }

    // Primary key MongoDB
    @Id
    private Integer id;

    private String namaPelanggan;

    private String alamat;

    private String noTelepon;

    private String noKtp;

    // Getter ID
    public Integer getId() {
        return id;
    }

    // Setter ID
    public void setId(Integer id) {
        this.id = id;
    }

    // Getter nama pelanggan
    public String getNamaPelanggan() {
        return namaPelanggan;
    }

    // Setter nama pelanggan
    public void setNamaPelanggan(String namaPelanggan) {
        this.namaPelanggan = namaPelanggan;
    }

    // Getter alamat
    public String getAlamat() {
        return alamat;
    }

    // Setter alamat
    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    // Getter no telepon
    public String getNoTelepon() {
        return noTelepon;
    }

    // Setter no telepon
    public void setNoTelepon(String noTelepon) {
        this.noTelepon = noTelepon;
    }

    // Getter no KTP
    public String getNoKtp() {
        return noKtp;
    }

    // Setter no KTP
    public void setNoKtp(String noKtp) {
        this.noKtp = noKtp;
    }
}