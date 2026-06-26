package com.consumir.pokemonapp.service;

import com.consumir.pokemonapp.model.Pokemon;
import com.fasterxml.jackson.databind.ObjectMapper;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class PokeApiService {
    private final OkHttpClient httpClient = new OkHttpClient();
    private final ObjectMapper mapper = new ObjectMapper();

    public Pokemon getPokemon(String nombre) throws Exception {
        String url = "https://pokeapi.co/api/v2/pokemon/" + nombre.toLowerCase();
        Request request = new Request.Builder().url(url).build();
        
        try (Response response = httpClient.newCall(request).execute()) {
            if (!response.isSuccessful()) throw new Exception("No se encontró el Pokémon: " + nombre);
            
            // Convierte el JSON de la API a nuestro objeto Pokemon
            return mapper.readValue(response.body().string(), Pokemon.class);
        }
    }
}