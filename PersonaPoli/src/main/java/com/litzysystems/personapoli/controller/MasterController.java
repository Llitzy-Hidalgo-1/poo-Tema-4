package com.litzysystems.personapoli.controller;

import com.litzysystems.personapoli.clases.Master;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;

public  class MasterController {

    @FXML
    private Label lblAge;

    @FXML
    private Label lblName;

    @FXML
    private Label lblNationality;

    @FXML
    private Label lblWork;


    @FXML
    public void initialize() {

        // se declaran los datos del Master
        Master master = new Master("Enrique") {
            @Override
            public String nombre() {
                return "Enrique";
            }
        };
        lblName.setText("Name: " + master.name());
        lblAge.setText("Age: " + master.age());
        lblWork.setText(" Age-: At the University ");
        lblNationality.setText("Nationality: " + master.nationality());
    }
    @FXML
    void onGoback(ActionEvent event) throws IOException {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/litzysystems/personapoli/main-view.fxml"));
        AnchorPane root = loader.load();
        Scene nuevaEscena = new Scene(root);
        stage.setScene(nuevaEscena);
        stage.show();
    }

    }




