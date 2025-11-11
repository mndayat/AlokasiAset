/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.mycompany.alokasiaset;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class DashboardController {

    @FXML
    private TextField namaField;
    @FXML
    private TextField alokasiField;
    @FXML
    private ComboBox<String> jenisCombo;
    @FXML
    private TableView<Aset> tabelAset;
    @FXML
    private TableColumn<Aset, String> namaColumn;
    @FXML
    private TableColumn<Aset, String> jenisColumn;
    @FXML
    private TableColumn<Aset, String> alokasiColumn;

    private ObservableList<Aset> data;

    @FXML
    public void initialize() {
        data = FXCollections.observableArrayList();

        namaColumn.setCellValueFactory(new PropertyValueFactory<>("nama"));
        jenisColumn.setCellValueFactory(new PropertyValueFactory<>("jenis"));
        alokasiColumn.setCellValueFactory(new PropertyValueFactory<>("alokasi"));
        tabelAset.setItems(data);

        jenisCombo.setItems(FXCollections.observableArrayList(
                "Saham", "Reksa Dana", "Obligasi", "Deposito", "Emas", "Properti"
        ));
    }

    @FXML
    private void tambahData() {
        String nama = namaField.getText();
        String jenis = jenisCombo.getValue();
        String alokasi = alokasiField.getText();

        if (nama.isEmpty() || jenis == null || alokasi.isEmpty()) {
            alert("Lengkapi semua data sebelum menambah!");
            return;
        }

        data.add(new Aset(nama, jenis, alokasi));
        clearInput();
    }

    @FXML
    private void ubahData() {
        Aset selected = tabelAset.getSelectionModel().getSelectedItem();
        if (selected != null) {
            selected.setNama(namaField.getText());
            selected.setJenis(jenisCombo.getValue());
            selected.setAlokasi(alokasiField.getText());
            tabelAset.refresh();
            clearInput();
        } else {
            alert("Pilih data yang ingin diubah!");
        }
    }

    @FXML
    private void hapusData() {
        Aset selected = tabelAset.getSelectionModel().getSelectedItem();
        if (selected != null) {
            data.remove(selected);
            clearInput();
        } else {
            alert("Pilih data yang ingin dihapus!");
        }
    }

    private void clearInput() {
        namaField.clear();
        jenisCombo.setValue(null);
        alokasiField.clear();
    }

    private void alert(String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Peringatan");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
