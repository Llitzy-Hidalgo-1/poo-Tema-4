package com.litzysystems.animalpolimorfismo.Clases;

public class Dog extends Animal{

    private String raza;
    public Dog(String raza) {
        this.raza = raza;
    }

    @Override
    public String sound() {
        return "WUAU WUAU";
    }

    @Override
    public int age () {
        return 2;
    }
}

