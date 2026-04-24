package jawaban1;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class MainApp extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        // Load file FXML buat narik desain UI yang udah dirancang
        FXMLLoader fxmlLoader = new FXMLLoader(MainApp.class.getResource("/jawaban1/karyawan-view.fxml"));

        // Set resolusi awal window aplikasinya
        Scene scene = new Scene(fxmlLoader.load(), 800, 600);

        // Konfigurasi judul dan nampilin stage ke layar
        stage.setTitle("Sistem Manajemen Data Karyawan - UTS PBO");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        // Entry point buat jalanin app JavaFX
        launch();
    }
}