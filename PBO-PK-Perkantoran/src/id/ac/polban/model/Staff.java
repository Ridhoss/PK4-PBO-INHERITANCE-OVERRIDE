/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.polban.model;

/**
 *
 * @author RIDHO
 */
public class Staff extends Pegawai {

    private Departement departement;
    private String jabatan;

    public Staff(Departement departement) {
        super();
        this.departement = departement;
        this.jabatan = "Staff Muda";
    }

    public Staff(Departement departement, String jabatan, String idPegawai, String nama, int gaji) {
        super(idPegawai, nama, gaji);
        this.departement = departement;
        this.jabatan = jabatan;
    }

    public Departement getDepartement() {
        return departement;
    }

    public String getStaff() {
        return jabatan;
    }

    @Override
    public String toString() {
        return "Staff: [Departement: " + departement.getNama() + ", Jabatan: " + jabatan + ", " + super.toString() + "]";
    }
}
