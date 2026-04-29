package com.litzysystems.mensajepolimorfismo.controller;

import com.litzysystems.mensajepolimorfismo.clases.Notification;
import com.litzysystems.mensajepolimorfismo.clases.NotificationEmail;
import com.litzysystems.mensajepolimorfismo.clases.NotificationSMS;
import com.litzysystems.mensajepolimorfismo.clases.NotificationWhatsApp;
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

    // Variable de referencia de la clase padre (Polimorfismo)
    private Notification notificacion;

    @FXML private Label lblMensaje;

    @FXML
    void onNotificacionEmail(ActionEvent event) {

        // Instanciamos el objeto específico

        notificacion = new NotificationEmail();
        // Mostramos el mensaje (asumiendo que tu método se llama enviar)
        lblMensaje.setText(notificacion.enviar());
    }

    @FXML
    void onNotificacionSMS(ActionEvent event) {
        notificacion = new NotificationSMS();
        lblMensaje.setText(notificacion.enviar());
    }

    @FXML
    void onNotificacionWhatsap(ActionEvent event) {
        notificacion = new NotificationWhatsApp();
        lblMensaje.setText(notificacion.enviar());
    }

    @FXML
    void onRegresar(ActionEvent event) throws IOException {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        // Asegúrate de que la ruta al FXML sea la correcta para tu menú principal
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/litzysystems/mensajepolimorfismo/main-view.fxml"));
        AnchorPane root = loader.load();
        Scene nuevaEscena = new Scene(root);
        stage.setScene(nuevaEscena);
        stage.show();
    }
}
