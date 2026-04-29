package com.litzysystems.animalpolimorfismo.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import java.io.IOException;

public class MainController {

    @FXML
    void onGato(ActionEvent event) throws IOException {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/litzysystems/animalpolimorfismo/cat-view.fxml"));
        AnchorPane root = loader.load();
        Scene nuevaEscena = new Scene(root);
        stage.setScene(nuevaEscena);
        stage.show();
    }


    @FXML
    private void onPerro(ActionEvent event) throws IOException {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/litzysystems/animalpolimorfismo/dog-view.fxml"));
        AnchorPane root = loader.load();
        Scene nuevaEscena = new Scene(root);
        stage.setScene(nuevaEscena);
        stage.show();
    }
}




