package com.litzysystems.animalpolimorfismo.Clases;

public class Cat extends Animal {

    private String color;

    public Cat(String color) {
        this.color = color;
    }

    @Override
    public String sound () {
        return "MIAU MIAU";
    }

    @Override
    public int age() {
        return 2;
    }
}

