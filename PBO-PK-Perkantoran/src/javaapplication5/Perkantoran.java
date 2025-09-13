/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication5;

import id.ac.polban.model.Departement;
import id.ac.polban.model.Manager;
import id.ac.polban.model.Pegawai;
import id.ac.polban.model.Staff;
import java.util.Scanner;

/**
 *
 * @author RIDHO
 */
public class Perkantoran {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Departement[] departements = {
            new Departement("Direktorat Teknologi Informasi"),
            new Departement("Direktorat Logistik"),
            new Departement("Direktorat Sumber Daya Anggota"),};

        Pegawai p1 = new Pegawai();
        System.out.println(p1.toString());

        Manager m1 = new Manager(departements[1]);
        System.out.println(m1.toString());

        Manager m2 = new Manager(departements[0], "023", "Ridho Sulistyo", 24000000);
        System.out.println(m2.toString());
        
        Staff s1 = new Staff(departements[1]);
        System.out.println(s1.toString());
        
        Staff s2 = new Staff(departements[0], "Ketua subbidang akademisi", "024", "Salma Arifah", 12000000);
        System.out.println(s2.toString());

//        Pegawai[] pegawais =  new Pegawai[100];
//        int count = 0;
//        
//        int exit = 0;
//        int pilih;
//        do {            
//            System.out.println("\nMenu:");
//            System.out.println("1. Tambah Pegawai");
//            System.out.println("2. Lihat data Pegawai");
//            System.out.println("3. Keluar");
//            System.out.print("Pilih: ");
//            pilih = sc.nextInt();
//            System.out.println("=========================");
//            
//            switch (pilih) {
//                case 1:
//                    int dep, gaji, id;
//                    String nama;
//                    
//                    System.out.print("Masukan ID Pegawai: ");
//                    id = sc.nextInt();
//                    
//                    System.out.print("Masukan Nama Pegawai: ");
//                    nama = sc.next();
//                    
//                    System.out.print("Masukan Gaji Pegawai: ");
//                    gaji = sc.nextInt();
//                    
//                    System.out.println("Pilihan Departement:");
//                    for (int i = 0; i < departements.length; i++) {
//                        System.out.println(i+1 + ". " + departements[i].getNama());
//                    }
//                    
//                    System.out.print("Pilih Departement: ");
//                    dep = sc.nextInt();
//                    
//                    pegawais[count++] = new Pegawai(id, nama, departements[dep-1].getNama(), gaji); 
//                    
//                    break;
//                case 2:
//                    System.out.println("Jumlah Departement = " + departements[0].getJml());
//                    System.out.println("==============================");
//                    for (int i = 0; i < pegawais.length; i++) {
//                        try {
//                            System.out.println(i+1 + ". " + pegawais[i].getId() + " || " + pegawais[i].getNama() + " || " + pegawais[i].getGaji() + " || ");
//                        } catch (Exception e) {
//                            break;
//                        }
//                    }
//                    
//                    break;
//                case 3:
//                    exit = 1;
//                    break;
//                default:
//                    System.out.println("Pilihan tidak ada!");
//            }
//        } while (exit != 1);
    }
}
