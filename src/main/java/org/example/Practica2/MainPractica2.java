package org.example.Practica2;

import java.util.List;

public class MainPractica2 {

    public static void main(String[] args) {

        System.out.println("Practica 2");

        List<Producto> productos = List.of(
                new Producto("Laptop", "Electrónica", 1200.00, 10),
                new Producto("Smartphone", "Electrónica", 800.00, 25),
                new Producto("Camiseta", "Ropa", 20.00, 100),
                new Producto("Pantalones", "Ropa", 40.00, 60),
                new Producto("Refrigerador", "Electrodomésticos", 1500.00, 5),
                new Producto("Microondas", "Electrodomésticos", 200.00, 15)
        );
    }
}
