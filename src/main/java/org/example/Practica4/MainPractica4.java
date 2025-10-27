package org.example.Practica4;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class MainPractica4 {

    public static void main(String[] args) {

        System.out.println("\nPractica 4\n");

        List<Empleado> empleados = List.of(
            new Empleado("Ana", 3000, "IT", 28),
            new Empleado("Luis", 2500, "HR", 35),
            new Empleado("Marta", 4000, "IT", 30),
            new Empleado("Carlos", 2200, "Finance", 45),
            new Empleado("Sofia", 3200, "IT", 29)
        );


        //Empleados con salario > 2000, ordenados por salario descendente
        System.out.println("1) Empleados con salario > 2000 (descendente):");
        List<Empleado> filtrados = empleados.stream()
                .filter(e -> e.getSalario() > 2000)
                .sorted(Comparator.comparingDouble(Empleado::getSalario).reversed())
                .toList();
        filtrados.forEach(System.out::println);

        //Salario promedio general
        double promedio = empleados.stream()
                .collect(Collectors.averagingDouble(Empleado::getSalario));
        System.out.println("\n2) Salario promedio general: " + promedio);

        //Agrupar por departamento y sumar salarios
        System.out.println("\n3) Suma de salarios por departamento:");
        Map<String, Double> sumaPorDepto = empleados.stream()
                .collect(Collectors.groupingBy(Empleado::getDepartamento, Collectors.summingDouble(Empleado::getSalario)));
        sumaPorDepto.forEach((dep, suma) -> System.out.println(dep + ": $" + suma));

        //Nombres de los 2 empleados más jóvenes
        System.out.println("\n4) Dos empleados más jóvenes:");
        List<String> jovenes = empleados.stream()
                .sorted(Comparator.comparingInt(Empleado::getEdad))
                .limit(2)
                .map(Empleado::getNombre)
                .toList();
        jovenes.forEach(System.out::println);

    }
}
