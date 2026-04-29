package com.litzysystems.tiendapolimorfismo.controller;

import com.litzysystems.tiendapolimorfismo.clases.Customers;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;

public  class ClientsController {

    @FXML
    private Label lblBuy;

    @FXML
    private Label lblName;

    @FXML
    private Label lblPricie;
    @FXML
    private Label lblSize;

    @FXML
    private Label lblStock;

    @FXML
    public void initialize() {

        // Se declararan los datos del cliente sobre su compra
        Customers clienntes  = new Customers("ropa") {
            @Override
            public String name() {
                return "";
            }

            @Override
            public double prece() {
                return 180;
            }

            @Override
            public String Size() {
                return "M";
            }

            @Override
            public double precie() {
                return 200;
            }

            @Override
            public String Talla() {
                return "";
            }
        };
        lblName.setText("Name: Levi's pants" );
        lblBuy.setText("Pants: 4 ");
        lblSize.setText("Size: M ");
        lblPricie.setText("Price:  200" );
        lblStock.setText("Stock: " + clienntes.Stock());
    }
    // ventana de regresar del menu
    @FXML
    void onGoback(ActionEvent event) throws IOException {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/litzysystems/tiendapolimorfismo/main-view.fxml"));
        AnchorPane root = loader.load();
        Scene nuevaEscena = new Scene(root);
        stage.setScene(nuevaEscena);
        stage.show();

          }

    }


