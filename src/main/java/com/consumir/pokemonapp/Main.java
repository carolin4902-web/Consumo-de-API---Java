package com.consumir.pokemonapp;

// Importamos nuestras clases de modelo y servicio usando el paquete correcto
import java.util.Scanner;

import com.consumir.pokemonapp.model.Pokemon;
import com.consumir.pokemonapp.service.PokeApiService;

public class Main {
    public static void main(String[] args) {
        // 1. Creamos una instancia de nuestro servicio
        PokeApiService apiService = new PokeApiService();
        
        // 2. Usamos Scanner para leer lo que escribas en la consola
        Scanner scanner = new Scanner(System.in);

        System.out.println("------------------------------------------");
        System.out.println("¡Bienvenido a la Poke-App de Java!");
        System.out.println("Escribe el nombre de un Pokémon (ej. pikachu, ditto, charizard):");
        
        String nombre = scanner.nextLine();

        try {
            // 3. Llamamos al servicio para obtener los datos
            System.out.println("Consultando la API...");
            Pokemon pokemon = apiService.getPokemon(nombre);
            
            // 4. Mostramos los resultados
            System.out.println("------------------------------------------");
            System.out.println("¡Pokémon encontrado con éxito!");
            System.out.println("Nombre: " + pokemon.getName().toUpperCase());
            System.out.println("Peso: " + pokemon.getWeight() + " hg");
            System.out.println("Altura: " + pokemon.getHeight() + " dm");
            System.out.println("------------------------------------------");
            
        } catch (Exception e) {
            // Manejo de errores si el nombre no existe o falla la conexión
            System.err.println("Error: No se pudo obtener la información. " + e.getMessage());
        } finally {
            // Cerramos el scanner para liberar recursos
            scanner.close();
        }
    }
}