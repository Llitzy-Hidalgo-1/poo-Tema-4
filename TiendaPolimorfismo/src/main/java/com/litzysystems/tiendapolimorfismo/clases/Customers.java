package com.litzysystems.tiendapolimorfismo.clases;



    public abstract class Customers extends Product {

        private  String compra  ;
        public Customers(String compra) {this.compra = compra;}

        @Override
        public String nombre() {
            return " Levi's jeans";
        }

        @Override
        public double precio() {
            return 185;
        }


        @Override
        public double Stock() {
            return 10;
        }



        }
