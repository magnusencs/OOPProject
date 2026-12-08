package com.mycompany.oopproject;

import java.time.LocalDate;

public class TugasPribadi extends Tugas {

    public TugasPribadi(String namaTugas, LocalDate deadline) {
        super(namaTugas, deadline);
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("Tugas Pribadi");
        System.out.println("Nama     : " + getNama());
        System.out.println("Deadline : " + getDeadline());
        System.out.println("Catatan  : " + getDetail().getCatatan());
        System.out.println("Status   : " + (getStatus() ? "Selesai" : "Belum selesai"));
    }
}