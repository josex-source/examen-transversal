package org.example.examen;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class MotorApp extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        URL fxmlUrl = MotorApp.class.getResource("/org/example/examen/MotorSur-view.fxml");
        if (fxmlUrl == null) {
            throw new IllegalStateException("No se encontró el archivo FXML en /org/example/examen/MotorSur-view.fxml");
        }

        FXMLLoader fxmlLoader = new FXMLLoader(fxmlUrl);
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("MotorSur - Gestión de Taller");
        stage.setScene(scene);
        stage.show();
    }
}