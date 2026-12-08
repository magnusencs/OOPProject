package com.mycompany.oopproject;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.beans.property.SimpleStringProperty;

import java.time.LocalDate;

public class TaskFlowController {

    @FXML
    private TextField namaTugasField;

    @FXML
    private TextField mataKuliahField;

    @FXML
    private DatePicker deadlinePicker;

    @FXML
    private ComboBox<String> jenisTugasCombo;

    @FXML
    private TableView<Tugas> tugasTable;

    @FXML
    private TableColumn<Tugas, String> namaColumn;

    @FXML
    private TableColumn<Tugas, LocalDate> deadlineColumn;

    @FXML
    private TableColumn<Tugas, String> jenisColumn;

    @FXML
    private TableColumn<Tugas, String> statusColumn;

    @FXML
    private Label totalTugasLabel;

    @FXML
    private Label selesaiLabel;

    private TaskFlowModel model;

    private ObservableList<Tugas> dataTugas;

    @FXML
    public void initialize() {

        model = new TaskFlowModel();

        dataTugas = FXCollections.observableArrayList(
                model.getDaftarTugas()
        );

        tugasTable.setItems(dataTugas);

        namaColumn.setCellValueFactory(
                new PropertyValueFactory<>("nama")
        );

        deadlineColumn.setCellValueFactory(
                new PropertyValueFactory<>("deadline")
        );

        jenisColumn.setCellValueFactory(cellData -> {

            Tugas tugas = cellData.getValue();

            if (tugas instanceof TugasKuliah) {
                return new SimpleStringProperty("Kuliah");
            }

            return new SimpleStringProperty("Pribadi");
        });

        statusColumn.setCellValueFactory(cellData -> {

            boolean status = cellData.getValue().getStatus();

            String text = status ? "Selesai" : "Belum Selesai";

            return new SimpleStringProperty(text);
        });

        jenisTugasCombo.setItems(
                FXCollections.observableArrayList(
                        "Kuliah",
                        "Pribadi"
                )
        );

        jenisTugasCombo.setValue("Kuliah");

        mataKuliahField.setDisable(false);

        jenisTugasCombo.setOnAction(event -> {

            boolean isKuliah = "Kuliah".equals(
                    jenisTugasCombo.getValue()
            );

            mataKuliahField.setDisable(!isKuliah);

            if (!isKuliah) {
                mataKuliahField.clear();
            }
        });

        updateStatistics();
    }

    @FXML
    private void handleTambahTugas() {

        String nama = namaTugasField.getText().trim();

        String jenis = jenisTugasCombo.getValue();

        LocalDate deadline = deadlinePicker.getValue();

        String mataKuliah = mataKuliahField.getText().trim();

        if (nama.isEmpty()) {

            DialogHelper.showWarning(
                    "Validasi",
                    "Nama tugas tidak boleh kosong!"
            );

            return;
        }

        if (deadline == null) {

            DialogHelper.showWarning(
                    "Validasi",
                    "Deadline harus dipilih!"
            );

            return;
        }

        if (jenis == null) {

            DialogHelper.showWarning(
                    "Validasi",
                    "Jenis tugas harus dipilih!"
            );

            return;
        }

        if (deadline.isBefore(LocalDate.now())) {

            DialogHelper.showWarning(
                    "Validasi",
                    "Deadline tidak boleh berada di masa lalu!"
            );

            return;
        }

        Tugas tugas;

        if (jenis.equals("Kuliah")) {

            if (mataKuliah.isEmpty()) {

                DialogHelper.showWarning(
                        "Validasi",
                        "Nama mata kuliah harus diisi!"
                );

                return;
            }

            tugas = new TugasKuliah(
                    nama,
                    deadline,
                    mataKuliah
            );

        } else {

            tugas = new TugasPribadi(
                    nama,
                    deadline
            );
        }

        model.tambahTugas(tugas);

        dataTugas.add(tugas);

        namaTugasField.clear();
        mataKuliahField.clear();
        deadlinePicker.setValue(null);

        updateStatistics();

        DialogHelper.showInfo(
                "Berhasil",
                "Tugas berhasil ditambahkan!"
        );
    }

    @FXML
    private void handleHapusTugas() {

        Tugas tugas = tugasTable.getSelectionModel()
                .getSelectedItem();

        if (tugas == null) {

            DialogHelper.showWarning(
                    "Peringatan",
                    "Pilih tugas yang ingin dihapus!"
            );

            return;
        }

        boolean confirm = DialogHelper.showConfirmation(
                "Konfirmasi",
                "Apakah Anda yakin ingin menghapus tugas ini?"
        );

        if (confirm) {

            model.hapusTugas(tugas);

            dataTugas.remove(tugas);

            updateStatistics();

            DialogHelper.showInfo(
                    "Berhasil",
                    "Tugas berhasil dihapus!"
            );
        }
    }

    @FXML
    private void handleToggleStatus() {

        Tugas tugas = tugasTable.getSelectionModel()
                .getSelectedItem();

        if (tugas == null) {

            DialogHelper.showWarning(
                    "Peringatan",
                    "Pilih tugas terlebih dahulu!"
            );

            return;
        }

        boolean statusBaru = !tugas.getStatus();

        model.ubahStatus(tugas, statusBaru);

        tugasTable.refresh();

        updateStatistics();
    }

    @FXML
    private void handleRefresh() {

        dataTugas.setAll(model.getDaftarTugas());

        tugasTable.refresh();

        updateStatistics();
    }

    private void updateStatistics() {

        int total = dataTugas.size();

        int selesai = 0;

        for (Tugas tugas : dataTugas) {

            if (tugas.getStatus()) {
                selesai++;
            }
        }

        totalTugasLabel.setText("Total Tugas: " + total);

        selesaiLabel.setText("Tugas Selesai: " + selesai);
    }
}