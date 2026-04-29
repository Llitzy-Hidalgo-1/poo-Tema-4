package com.litzysystems.mensajepolimorfismo.clases;

public class NotificationWhatsApp extends Notification {
    @Override
    public String esend() {
        return "";
    }

    @Override
    public String enviar() {
        //System.out.println(" Enviando WhatsApp con cifrado: " );
        return (" Sending WhatsApp messages with encryption: " );
    }
}