package org.example.Practica2;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class MainPractica2 {

    public static void main(String[] args) {

        System.out.println("\nPractica 2\n");

        List<Producto> productos = List.of(
                new Producto("Laptop", "Electrónica", 1200.00, 10),
                new Producto("Smartphone", "Electrónica", 800.00, 25),
                new Producto("Camiseta", "Ropa", 20.00, 100),
                new Producto("Pantalones", "Ropa", 40.00, 60),
                new Producto("Refrigerador", "Electrodomésticos", 1500.00, 5),
                new Producto("Microondas", "Electrodomésticos", 200.00, 15)
        );

        //Listar los productos con precio > 100, ordenados por precio descendente
        List<Producto> caros = productos.stream()
                .filter(p -> p.getPrecio() > 100)
                .sorted(Comparator.comparingDouble(Producto::getPrecio).reversed())
                .toList();

        System.out.println("Productos con precio > 100:");
        caros.forEach(System.out::println);



        //Agrupar por categoría y calcular el stock total
        Map<String, Integer> stockPorCategoria = productos.stream()
                .collect(Collectors.groupingBy(Producto::getCategoria, Collectors.summingInt(Producto::getStock)
                ));

        System.out.println("\nStock total por categoría:");
        stockPorCategoria.forEach((categoria, total) ->
                System.out.println(categoria + ": " + total));



        //Generar un String con nombre y precio separados por ";"
        String nombresYPrecios = productos.stream()
                .map(p -> p.getNombre() + " - $" + p.getPrecio())
                .collect(Collectors.joining("; "));

        System.out.println("\nString con nombre y precio:");
        System.out.println(nombresYPrecios);

        //Calcular precio promedio general y por categoría
        double promedioGeneral = productos.stream()
                .mapToDouble(Producto::getPrecio)
                .average()
                .orElse(0.0);

        System.out.println("\nPrecio promedio general: $" + promedioGeneral);

        Map<String, Double> promedioPorCategoria = productos.stream()
                .collect(Collectors.groupingBy(Producto::getCategoria, Collectors.averagingDouble(Producto::getPrecio)));

        System.out.println("\nPrecio promedio por categoría:");
        promedioPorCategoria.forEach((categoria, promedio) ->
                System.out.println(categoria + ": $" + promedio));
    }

    }
