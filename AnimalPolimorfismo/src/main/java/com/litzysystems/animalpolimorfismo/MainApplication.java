package com.litzysystems.animalpolimorfismo;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class MainApplication extends Application {
    public static Stage ventana;
    @Override
    public void start(Stage stage) throws IOException {
        ventana = stage;
        FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("/com/litzysystems/animalpolimorfismo/main-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        stage.setTitle("Hello");
        stage.setScene(scene);
        stage.show();
    }
    public static void main (String[] args){
        launch();
    }
}
