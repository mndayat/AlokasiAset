/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.alokasiaset;

public class Aset {
    private String nama;
    private String jenis;
    private String alokasi;

    public Aset(String nama, String jenis, String alokasi) {
        this.nama = nama;
        this.jenis = jenis;
        this.alokasi = alokasi;
    }

    // Pastikan ada Getter dan Setter sesuai kebutuhan TableView
    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getJenis() {
        return jenis;
    }

    public void setJenis(String jenis) {
        this.jenis = jenis;
    }

    public String getAlokasi() {
        return alokasi;
    }

    public void setAlokasi(String alokasi) {
        this.alokasi = alokasi;
    }
}