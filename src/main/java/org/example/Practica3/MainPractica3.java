package org.example.Practica3;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class MainPractica3 {

    public static void main(String[] args) {
        System.out.println("\nPractica 3\n");

        List<Libro> libros = List.of(
            new Libro("El Quijote", "Miguel de Cervantes", 863, 19.99),
            new Libro("Cien Años de Soledad", "Gabriel García Márquez", 417, 14.99),
            new Libro("1984", "George Orwell", 328, 9.99),
            new Libro("La Sombra del Viento", "Carlos Ruiz Zafón", 576, 12.99),
                new Libro("La Galatea", "Miguel de Cervantes", 320, 10.99),
                new Libro("El amor en los tiempos del cólera", "Gabriel García Márquez", 348, 11.99)

        );



        //Títulos de libros con más de 300 páginas, ordenados alfabéticamente
        List<String> largos = libros.stream()
                .filter(l -> l.getPaginas() > 300)
                .map(Libro::getTitulo)
                .sorted()
                .toList();

        System.out.println("Libros con más de 300 páginas:");
        largos.forEach(System.out::println);



        //Promedio de páginas de todos los libros
        double promedioPaginas = libros.stream()
                .mapToInt(Libro::getPaginas)
                .average()
                .orElse(0.0);

        System.out.println("\nPromedio de páginas: " + promedioPaginas);



        //Agrupar libros por autor y contar cuántos tiene cada uno
        Map<String, Long> librosPorAutor = libros.stream()
                .collect(Collectors.groupingBy(Libro::getAutor, Collectors.counting() ));

        System.out.println("\nCantidad de libros por autor:");
        librosPorAutor.forEach((autor, cantidad) ->
                System.out.println(autor + ": " + cantidad));



        //Obtener el libro más caro
        Libro masCaro = libros.stream()
                .max(Comparator.comparingDouble(Libro::getPrecio))
                .orElse(null);

        System.out.println("\nLibro más caro:");
        System.out.println(masCaro);
    }


    }
