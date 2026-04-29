package com.litzysystems.mensajepolimorfismo.clases;

public class NotificationSMS extends Notification {
    @Override
    public String esend() {
        return "";
    }

    @Override
    public  String enviar () {
       // System.out.println(" Enviando SMS al celular: " );
        return ("Sending SMS to the cell phone" );
    }

}