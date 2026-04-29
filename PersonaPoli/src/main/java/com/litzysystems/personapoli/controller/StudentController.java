package com.litzysystems.personapoli.controller;

import com.litzysystems.personapoli.clases.Student;
import com.litzysystems.personapoli.clases.Student;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;

public class StudentController {

    @FXML
    private Label lblAge;

    @FXML
    private Label lblDeport;

    @FXML
    private Label lblName;

    @FXML
    private Label lblStudent;

    public void initialize() {


        // Se declaran los datos  del alumno
        Student student = new Student("Juan");
        lblName.setText("Name: Juan");
        lblAge.setText("Age: " + student.age());
        lblStudent.setText("Student: POO");
        lblDeport.setText("Deport: Soccer");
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
