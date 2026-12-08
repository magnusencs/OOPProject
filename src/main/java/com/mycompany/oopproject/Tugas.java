package com.mycompany.oopproject;

import java.time.LocalDate;
import java.io.Serializable;

public abstract class Tugas implements DapatDitandai, Serializable {

    private static final long serialVersionUID = 1L;

    private String namaTugas;
    private boolean statusSudah = false;
    private LocalDate deadline;

    // Composition
    private DetailTugas detail;

    public Tugas(String namaTugas, LocalDate deadline) {
        this.deadline = deadline;
        this.namaTugas = namaTugas;
        this.detail = new DetailTugas();
    }

    public void setStatus(boolean s) {
        this.statusSudah = s;
    }

    public String getNama() {
        return namaTugas;
    }

    public boolean getStatus() {
        return statusSudah;
    }

    public LocalDate getDeadline() {
        return this.deadline;
    }

    public DetailTugas getDetail() {
        return detail;
    }

    public void setNama(String namaTugas) {
        if (namaTugas == null || namaTugas.isBlank()) return;
        this.namaTugas = namaTugas;
    }

    public void setDeadline(LocalDate deadline) {
        if (deadline == null) return;
        this.deadline = deadline;
    }

    public abstract void tampilkanInfo();
}