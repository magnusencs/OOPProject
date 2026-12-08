package com.mycompany.oopproject;

import java.io.*;
import java.util.Vector;

public class FileManager {

    private static final String FILE_NAME = "tugas.dat";

    // Serialization
    public static void backup(Vector<Tugas> daftarTugas) {

        try (FileOutputStream file = new FileOutputStream(FILE_NAME);
             ObjectOutputStream output = new ObjectOutputStream(file)) {

            output.writeObject(daftarTugas);

            System.out.println("Backup berhasil disimpan.");

        } catch (IOException e) {
            System.out.println("Gagal melakukan backup.");
            e.printStackTrace();
        }
    }

    // Deserialization
    @SuppressWarnings("unchecked")
    public static Vector<Tugas> restore() {

        try (FileInputStream file = new FileInputStream(FILE_NAME);
             ObjectInputStream input = new ObjectInputStream(file)) {

            Vector<Tugas> daftarTugas =
                    (Vector<Tugas>) input.readObject();

            System.out.println("Data berhasil dipulihkan.");

            return daftarTugas;

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Gagal memulihkan data.");
            e.printStackTrace();

        }

        return new Vector<>();
    }
}