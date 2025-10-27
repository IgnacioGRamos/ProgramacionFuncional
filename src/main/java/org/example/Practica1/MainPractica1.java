package org.example.Practica1;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class MainPractica1 {
    public static void main(String[] args) {

        System.out.println("\nPractica 1\n");

        List<Alumno> alumnos = new ArrayList<>();


        alumnos.add(new Alumno("Juan", 8.5, 2));
        alumnos.add(new Alumno("María", 9.0, 3));
        alumnos.add(new Alumno("Pedro", 7.5, 1));
        alumnos.add(new Alumno("Ana", 6.0, 2));
        alumnos.add(new Alumno("Luis", 5.5, 3));

        // 1) Nombres de alumnos aprobados (nota >= 7) en mayúsculas y ordenados
        List<String> aprobadosMayusSorted = alumnos.stream()
                .filter(a -> a.getNota() >= 7)
                .map(a -> a.getNombre().toUpperCase())
                .sorted()
                .collect(Collectors.toList());
        System.out.println("Aprobados (mayús, ordenados): " + aprobadosMayusSorted);

        // 2) Promedio general de notas
        double promedio = alumnos.stream()
                .mapToDouble(Alumno::getNota)
                .average()
                .orElse(0.0);
        System.out.println("Promedio general: " + promedio);

        // 3) Agrupar alumnos por curso usando Collectors.groupingBy()
        Map<Integer, List<Alumno>> alumnosPorCurso = alumnos.stream()
                .collect(Collectors.groupingBy(Alumno::getCurso));
        System.out.println("Alumnos por curso: " + alumnosPorCurso);

        // 4) Obtener los 3 mejores promedios
        List<Alumno> top3 = alumnos.stream()
                .sorted(Comparator.comparingDouble(Alumno::getNota).reversed())
                .limit(3)
                .collect(Collectors.toList());
        System.out.println("Top 3 alumnos: " + top3);
    }
}
