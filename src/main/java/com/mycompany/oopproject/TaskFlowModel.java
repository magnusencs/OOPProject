package com.mycompany.oopproject;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class TaskFlowModel {

    private final ArrayList<Tugas> daftarTugas = new ArrayList<>();

    private static final String FILE_NAME = "taskflow-data.dat";

    public TaskFlowModel() {
        loadData();
    }

    public ArrayList<Tugas> getDaftarTugas() {
        return daftarTugas;
    }

    public void tambahTugas(Tugas tugas) {
        if (tugas != null) {
            daftarTugas.add(tugas);
            saveData();
        }
    }

    public void hapusTugas(Tugas tugas) {
        if (tugas != null) {
            daftarTugas.remove(tugas);
            saveData();
        }
    }

    public void ubahStatus(Tugas tugas, boolean status) {
        if (tugas != null) {
            tugas.setStatus(status);
            saveData();
        }
    }

    public void saveData() {
        try (ObjectOutputStream output = new ObjectOutputStream(
                new FileOutputStream(FILE_NAME))) {

            output.writeObject(daftarTugas);

        } catch (IOException e) {
            System.err.println("Gagal menyimpan data: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public void loadData() {
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return;
        }

        try (ObjectInputStream input = new ObjectInputStream(
                new FileInputStream(file))) {

            Object data = input.readObject();

            if (data instanceof List<?>) {
                daftarTugas.clear();
                daftarTugas.addAll((List<Tugas>) data);
            }

        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Gagal memuat data: " + e.getMessage());
        }
    }
}