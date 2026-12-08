package com.mycompany.oopproject;

import java.time.LocalDate;

public class TugasKuliah extends Tugas {

    private String mataKuliah;

    public TugasKuliah(String namaTugas, LocalDate deadline, String mataKuliah) {
        super(namaTugas, deadline);
        this.mataKuliah = mataKuliah;
    }

    public String getMataKuliah() {
        return mataKuliah;
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("Tugas Kuliah");
        System.out.println("Nama       : " + getNama());
        System.out.println("Mata Kuliah: " + mataKuliah);
        System.out.println("Deadline   : " + getDeadline());
        System.out.println("Catatan    : " + getDetail().getCatatan());
        System.out.println("Status     : " + (getStatus() ? "Selesai" : "Belum selesai"));
    }
}