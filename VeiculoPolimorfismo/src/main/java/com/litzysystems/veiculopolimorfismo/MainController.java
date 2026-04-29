package com.litzysystems.veiculopolimorfismo;

import com.litzysystems.veiculopolimorfismo.clases.SportsCar;
import com.litzysystems.veiculopolimorfismo.clases.AutoElectric;
import com.litzysystems.veiculopolimorfismo.clases.Vehicle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;

public class MainController {

    // Mejor nombre de variable
    Vehicle vehicle = new SportsCar();

    @FXML
    private Label lblMensaje;

    @FXML
    void onSportCar(ActionEvent event) {
        vehicle = new SportsCar();
        lblMensaje.setText(vehicle.acelerar());
    }

    @FXML
    void onAutoElectric(ActionEvent event) {
        vehicle = new AutoElectric();
        lblMensaje.setText(vehicle.acelerar());
    }

    @FXML
    void onGoback(ActionEvent event) throws IOException {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/litzysystems/veiculopolimorfismo/main-view.fxml"));

        AnchorPane root = loader.load();
        Scene nuevaEscena = new Scene(root);

        stage.setScene(nuevaEscena);
        stage.show();
    }


    }



