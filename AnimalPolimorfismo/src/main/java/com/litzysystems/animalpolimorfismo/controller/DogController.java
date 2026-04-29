package com.litzysystems.animalpolimorfismo.controller;

import com.litzysystems.animalpolimorfismo.Clases.Dog;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;

public class DogController {

    @FXML
    private Label lblAge;

    @FXML
    private Label lblRace;

    @FXML
    private Label lblSound;


public void initialize() {

        Dog dog = new Dog("Doverman");
        lblRace.setText("Race: Doverman");
        lblAge.setText("The dog's age is: " + dog.age());
        lblSound.setText("Sound: " + dog.sound());
    }

    @FXML
    void onGoback(ActionEvent event) throws IOException {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/litzysystems/animalpolimorfismo/main-view.fxml"));
        AnchorPane root = loader.load();
        Scene nuevaEscena = new Scene(root);
        stage.setScene(nuevaEscena);
        stage.show();

    }

    }



