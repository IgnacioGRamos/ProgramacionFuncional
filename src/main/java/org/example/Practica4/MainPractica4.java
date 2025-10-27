package org.example.Practica4;

import java.util.List;

public class MainPractica4 {

    public static void main(String[] args) {

        System.out.println("\nPractica 4");

        List<Empleado> empleados = List.of(
            new Empleado("Ana", 3000, "IT", 28),
            new Empleado("Luis", 2500, "HR", 35),
            new Empleado("Marta", 4000, "IT", 30),
            new Empleado("Carlos", 2200, "Finance", 45),
            new Empleado("Sofia", 3200, "IT", 29)
        );


    }
}
