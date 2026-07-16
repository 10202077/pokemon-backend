package com.xiaodi.pokemon_backend.service;

import com.xiaodi.pokemon_backend.entity.Pokemon;
import com.xiaodi.pokemon_backend.mapper.PokemonMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PokemonServiceImpl implements PokemonService{

    //字段注入
    /*@Autowired
    private PokemonMapper pokemonMapper;*/

    //构造函数注入
    private final PokemonMapper pokemonMapper;

    public PokemonServiceImpl(PokemonMapper pokemonMapper){
        this.pokemonMapper = pokemonMapper;
    }

    @Override
    public List<Pokemon> getPokemonByPage(int page, int size) {
        int offset = (page - 1) * size;
        return pokemonMapper.selectByPage(offset,size);
    }

    @Override
    public List<Pokemon> getAllPokemon() {
        return pokemonMapper.selectList(null);
    }

    @Override
    public List<Pokemon> getPokemonByType(String type) {
        return pokemonMapper.selectByType(type);
    }

    @Override
    public List<Pokemon> getPokemonByName(String name) {
        return pokemonMapper.selectByName(name);
    }

    @Override
    public List<Pokemon> getPokemonById(int id) {
        return pokemonMapper.selectById(id);
    }

    @Override
    public List<Pokemon> getPokByTrainerId(int id) {
        return pokemonMapper.selectByTrainerOwnPok(id);
    }



    @Override
    public Pokemon addPokemon(Pokemon pokemon) {
        int insert = pokemonMapper.insert(pokemon);
        if(insert > 0){
            return pokemon;
        }else {
            return null;
        }
    }

    @Override
    public boolean updatePokById(Pokemon pokemon) {
        return pokemonMapper.updateById(pokemon) > 0;
    }

    @Override
    public boolean deletePokemon(Integer id) {
        return pokemonMapper.deleteById(id) > 0;
    }


}
