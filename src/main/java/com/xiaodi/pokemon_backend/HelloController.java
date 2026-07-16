package com.xiaodi.pokemon_backend;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.xiaodi.pokemon_backend.common.Result;
import com.xiaodi.pokemon_backend.entity.Pokemon;
import com.xiaodi.pokemon_backend.mapper.PokemonMapper;
import com.xiaodi.pokemon_backend.service.PokemonService;
import com.xiaodi.pokemon_backend.service.PokemonServiceImpl;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class HelloController {


    /*@Autowired
    private PokemonService pokemonService;*/

    private final PokemonService pokemonService;

    public HelloController(PokemonService pokemonService){
        this.pokemonService = pokemonService;
    }


    @GetMapping("/hello")
    public String hello(){
        return "你好，训练家！";
    }

    //查询
    @GetMapping("/pokemon/list")
    public Result<List<Pokemon>> listPokemon(){
        List<Pokemon> list = pokemonService.getAllPokemon();
        return Result.success(list);
    }


    //添加
    @PostMapping("/pokemon/add")
    public Result<Pokemon> addPokemon(@Valid @RequestBody Pokemon pokemon){
        Pokemon p = pokemonService.addPokemon(pokemon);
        return Result.success(p);

    }

    //2.修改精灵（按ID更新）
    @PutMapping("/pokemon/update")
    public Result<String> updatePokemon(@RequestBody Pokemon pokemon){
        boolean success = pokemonService.updatePokById(pokemon);
        return success ? Result.success("修改成功"):Result.error(500,"修改失败");
    }

    //删除精灵（按ID删除）
    @DeleteMapping("/pokemon/delete/{id}") //{id}是路径参数，动态获取要删除的ID
    public Result<String> deletePokemon(@PathVariable Integer id){ //@pathvariable 获取路径里的{id}
        boolean success = pokemonService.deletePokemon(id);//按住键ID删除
        return success ? Result.success("删除成功"):Result.error(500,"删除失败");
    }


    @GetMapping("/pokemon/type/{type}")
    public Result<List<Pokemon>> getByType(@PathVariable String type){
        List<Pokemon> list = pokemonService.getPokemonByType(type);
        return Result.success(list);
    }

    @GetMapping("/pokemon/name/{name}")
    public Result<List<Pokemon>> getByName(@PathVariable String name){
        List<Pokemon> list = pokemonService.getPokemonByName(name);
        return Result.success(list);

    }

    @GetMapping("/pokemon/id/{id}")
    public Result<List<Pokemon>> getById(@PathVariable int id){
        List<Pokemon> list = pokemonService.getPokemonById(id);
        return Result.success(list);
    }



    @GetMapping("/pokemon/TrainerOwnPok/{id}")
    public Result<List<Pokemon>> getByTrainerId(@PathVariable int id){
        return Result.success(pokemonService.getPokByTrainerId(id));
    }


    @GetMapping("/pokemon/page")
    public Result<List<Pokemon>> getPokemonByPage(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "5") int size
    ){

        List<Pokemon> list = pokemonService.getPokemonByPage(page,size);
        return Result.success(list);

    }




}


