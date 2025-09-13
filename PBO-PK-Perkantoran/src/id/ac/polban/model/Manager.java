/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.polban.model;

/**
 *
 * @author RIDHO
 */
public class Manager extends Pegawai {

    private Departement departement;

    public Manager(Departement departement) {
        super();
        this.departement = departement;
    }

    public Manager(Departement departement, String idPegawai, String nama, int gaji) {
        super(idPegawai, nama, gaji);
        this.departement = departement;
    }

    public Departement getDepartement() {
        return departement;
    }

    @Override
    public String toString() {
        return "Manager: [Departement: " + departement.getNama() + ", " + super.toString() + "]";
    }
}
