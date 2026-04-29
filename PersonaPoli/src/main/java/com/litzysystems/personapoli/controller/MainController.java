package com.litzysystems.personapoli.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;


public class MainController {

    @FXML
    void onStudent(ActionEvent event) throws  Exception{
        Parent root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/com/litzysystems/personapoli/student-view.fxml")));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene( new Scene(root));
    }

    @FXML
    void onMaster (ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/com/litzysystems/personapoli/master-view.fxml")));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene( new Scene(root));
    }

    }
