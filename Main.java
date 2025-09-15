package org.example;


import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {

        List<Producto> listaProductos = new ArrayList();
        Producto producto1 = new Producto("teclado",34.3,"computacion",5);
        Producto producto2 = new Producto("mouse",23,"computacion",3);
        Producto producto3 = new Producto("leche entera",22.2,"lacteos",77);
        Producto producto4 = new Producto("crema de leche",123.2,"lacteos",88);

        listaProductos.add(producto1);
        listaProductos.add(producto2);
        listaProductos.add(producto3);
        listaProductos.add(producto4);

        //1. Productos con precio mayor a 100, ordenados descendente

        List<Producto>mayor= listaProductos.stream()
                .filter(a->a.getPrecio()>=100)
                .sorted(Comparator.comparingDouble(Producto::getPrecio).reversed())
                .toList();
        System.out.println(mayor);
        //--------------------------------------------------------
        //2. Agrupar productos por categoría y calcular stock total

        Map<String, Integer> stockPorCategoria = listaProductos.stream()
                .collect(Collectors.groupingBy(
                        Producto::getCategoria,
                        Collectors.summingInt(Producto::getStock)
                ));
        stockPorCategoria.forEach((categoria, stock) ->
                System.out.println(categoria + " -> stock total: " + stock));
        //-----------------------------------------------
        //3. Generar un String con nombre y precio separado por “;”

        String reporte = listaProductos.stream()
                .map(p -> p.getNombre() + " $" + p.getPrecio())
                .collect(Collectors.joining("; "));

        System.out.println("Reporte: " + reporte);
        //-----------------------------------------------
        //4. Calcular precio promedio general y por categoría
        // general

        double promedioGeneral = listaProductos.stream()
                .mapToDouble(Producto::getPrecio)
                .average()
                .orElse(0.0);

        System.out.println("Promedio general: $" + promedioGeneral);

        //por categoria

        Map<String, Double> promedioPorCategoria = listaProductos.stream()
                .collect(Collectors.groupingBy(
                        Producto::getCategoria,
                        Collectors.averagingDouble(Producto::getPrecio)
                ));

        promedioPorCategoria.forEach((cat, prom) ->
                System.out.println(cat + " -> promedio: $" + prom));


    }
}