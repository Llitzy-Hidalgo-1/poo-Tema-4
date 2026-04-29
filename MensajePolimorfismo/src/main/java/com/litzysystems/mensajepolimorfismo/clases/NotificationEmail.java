package com.litzysystems.mensajepolimorfismo.clases;

public class NotificationEmail extends Notification {

    @Override
    public String esend() {
        return "";
    }

    @Override
    public String enviar() {
        System.out.println(" Enviando Email con el texto: " );
        return (" Sending Email with the text: " );
    }
}