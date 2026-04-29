package com.litzysystems.tiendapolimorfismo.clases;

public abstract class Clothes extends Product {
    private  String type; // shirt, pants.

    public Clothes(String name){

     }

    @Override
    public String name() {
        return "shirt";
    }


    @Override
    public double precie() {
        return 200;
    }

    @Override
    public String Size() {
        return "L";
    }

 @Override
public double Stock() {
    return 10;
}


}
