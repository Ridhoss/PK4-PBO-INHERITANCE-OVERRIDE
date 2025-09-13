/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.polban.model;

/**
 *
 * @author RIDHO
 */
public class Departement {

    private String nama;
    private static int jumlahDepartement = 0;
    
    public Departement(String nama) {
        this.nama = nama;
        jumlahDepartement++;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }
    
    public int getJml() {
        return jumlahDepartement;
    }
}
