package com.xiaodi.pokemon_backend.service;

import com.xiaodi.pokemon_backend.entity.Pokemon;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface  PokemonService {
    List<Pokemon> getPokemonByPage(int page,int size);
    List<Pokemon> getAllPokemon();
    List<Pokemon> getPokemonByType(String type);
    List<Pokemon> getPokemonByName(String name);
    List<Pokemon> getPokemonById(int id);
    List<Pokemon> getPokByTrainerId(int id);
    boolean updatePokById(Pokemon pokemon);
    boolean deletePokemon(Integer id);
    Pokemon addPokemon(Pokemon pokemon);

}
