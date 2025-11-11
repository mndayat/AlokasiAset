/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.alokasiaset;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        // Memuat FXML (Dashboard.fxml)
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("Dashboard.fxml")); 
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Manajemen Alokasi Aset");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}