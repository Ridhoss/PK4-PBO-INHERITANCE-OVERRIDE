/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.polban.model;

/**
 *
 * @author RIDHO
 */
public class Pegawai {

    private String idpekerja;
    private String nama;
    private int gaji;

    public Pegawai() {
        this.idpekerja = "000";
        this.nama = "John Doe";
        this.gaji = 0;
    }

    public Pegawai(String idpekerja, String nama, int gaji) {
        this.idpekerja = idpekerja;
        this.nama = nama;
        this.gaji = gaji;
    }

    public String getNama() {
        return nama;
    }

    public String getId() {
        return idpekerja;
    }

    public int getGaji() {
        return gaji;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setId(String idpekerja) {
        this.idpekerja = idpekerja;
    }

    public void setGaji(int gaji) {
        this.gaji = gaji;
    }

    public String toString() {
        return "Pegawai: [id: " + idpekerja + ", nama: " + nama + ", gaji: " + gaji + "]";
    }
}
