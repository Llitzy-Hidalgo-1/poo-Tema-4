package com.litzysystems.veiculopolimorfismo.clases;

public class SportsCar extends Vehicle {

    @Override
    public String acelerar() {
       // System.out.println("Auto Deportivo: ¡De 0 a 100 km/h en 3 segundos");
        return "Auto Sporty: ¡de 0 a 100 km/h on 3 Seconds";
    }
}