package com.litzysystems.tiendapolimorfismo.controller;

import com.litzysystems.tiendapolimorfismo.clases.Clothes;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;

public class ClothingController {

    @FXML
    private Label lblColor;

    @FXML
    private Label lblName;

    @FXML
    private Label lblSize;

    @FXML
    private Label lblStock;


    @FXML
    public void initialize() {

        Clothes clothes = new Clothes("\n" + "Method") {
            @Override
            public double prece() {
                return 180;
            }

            @Override
            public String Talla() {
                return "M";
            }

            @Override
            public String nombre() {
                return "Shirt";
            }

            @Override
            public double precio() {
                return 0;
            }
        };
        lblName.setText(("Name: Shirt"));
        lblColor.setText("Color: White");
        lblSize.setText("size: L ");
        lblStock.setText("Stock: 10 ");
    }

    @FXML
    void onAgregar(ActionEvent event) throws IOException {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/litzysystems/tiendapolimorfismo/main-view.fxml"));
        AnchorPane root = loader.load();
        Scene nuevaEscena = new Scene(root);
        stage.setScene(nuevaEscena);
        stage.show();
    }
}




