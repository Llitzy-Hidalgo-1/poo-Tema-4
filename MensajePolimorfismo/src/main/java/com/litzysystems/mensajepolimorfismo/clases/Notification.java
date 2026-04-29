package com.litzysystems.mensajepolimorfismo.clases;

public abstract class Notification {
    public abstract String esend();

    public String enviar() {
        // System.out.println("Enviando notificación genérica: " );
        return ("Sending generic notification: ");
    }

}
