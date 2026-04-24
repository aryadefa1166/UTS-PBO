package jawaban1;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class KaryawanController {
    @FXML private TextField txtId, txtNama, txtPosisi, txtGaji;
    @FXML private TableView<Karyawan> tableKaryawan;
    @FXML private TableColumn<Karyawan, String> colId, colNama, colPosisi;
    @FXML private TableColumn<Karyawan, Double> colGaji;
    @FXML private Label lblTotalGaji;

    // Bikin objek Perusahaan buat ngelola datanya
    private Perusahaan perusahaan = new Perusahaan();

    @FXML
    public void initialize() {
        // Mapping kolom di UI sama atribut yang ada di class Karyawan
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNama.setCellValueFactory(new PropertyValueFactory<>("nama"));
        colPosisi.setCellValueFactory(new PropertyValueFactory<>("posisi"));
        colGaji.setCellValueFactory(new PropertyValueFactory<>("gaji"));

        // Masukin data dari Perusahaan ke tabel UI
        tableKaryawan.setItems(perusahaan.getDaftarKaryawan());
        updateTotalGaji();
    }

    @FXML
    protected void onTambahClick() {
        try {
            // Ambil inputan dari textfield
            String id = txtId.getText();
            double gaji = Double.parseDouble(txtGaji.getText());

            Karyawan k = new Karyawan(id, txtNama.getText(), txtPosisi.getText(), gaji);

            perusahaan.tambahKaryawan(k);
            bersihkanForm();
            updateTotalGaji();
        } catch (NumberFormatException e) {
            tampilkanAlert(Alert.AlertType.ERROR, "Error", "Format gaji harus angka valid.");
        } catch (Exception e) {
            tampilkanAlert(Alert.AlertType.ERROR, "Error", e.getMessage());
        }
    }

    @FXML
    protected void onUpdateClick() {
        // Ambil baris data mana yang lagi diklik user di tabel
        Karyawan selected = tableKaryawan.getSelectionModel().getSelectedItem();

        if (selected != null) {
            try {
                // Lempar tugas update ke class Perusahaan
                perusahaan.ubahPosisiKaryawan(selected.getId(), txtPosisi.getText());
                perusahaan.ubahGajiKaryawan(selected.getId(), Double.parseDouble(txtGaji.getText()));

                tableKaryawan.refresh();
                bersihkanForm();
                updateTotalGaji();
            } catch (NumberFormatException e) {
                tampilkanAlert(Alert.AlertType.ERROR, "Error", "Format gaji harus angka valid.");
            } catch (Exception e) {
                tampilkanAlert(Alert.AlertType.ERROR, "Error", e.getMessage());
            }
        } else {
            tampilkanAlert(Alert.AlertType.WARNING, "Peringatan", "Pilih karyawan untuk diubah.");
        }
    }

    @FXML
    protected void onHapusClick() {
        Karyawan selected = tableKaryawan.getSelectionModel().getSelectedItem();
        if (selected != null) {
            try {
                perusahaan.hapusKaryawan(selected);
                bersihkanForm();
                updateTotalGaji();
            } catch (Exception e) {
                tampilkanAlert(Alert.AlertType.ERROR, "Error", e.getMessage());
            }
        } else {
            tampilkanAlert(Alert.AlertType.WARNING, "Peringatan", "Pilih karyawan untuk dihapus.");
        }
    }

    // Fungsi buat update text label total gaji di pojok bawah
    private void updateTotalGaji() {
        if (lblTotalGaji != null) {
            lblTotalGaji.setText(String.format("Total Beban Gaji: Rp %,.2f", perusahaan.hitungTotalGaji()));
        }
    }

    // Fungsi buat ngosongin form abis aksi CRUD
    private void bersihkanForm() {
        txtId.clear(); txtNama.clear(); txtPosisi.clear(); txtGaji.clear();
    }

    private void tampilkanAlert(Alert.AlertType tipe, String judul, String pesan) {
        Alert alert = new Alert(tipe);
        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }
}