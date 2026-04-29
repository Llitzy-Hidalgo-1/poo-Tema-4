package com.litzysystems.personapoli.clases;


public abstract class Master extends Person {

    private  String trabaja ;
    public Master(String trabaja) {
        this.trabaja = trabaja;
    }
    public String nationality (){return "African";}

    @Override
    public String name() {
        return "Enrique";
    }

    @Override
    public int age() {
        return 56;
    }

}




















