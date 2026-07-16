package com.xiaodi.pokemon_backend;

import com.xiaodi.pokemon_backend.entity.Pokemon;
import com.xiaodi.pokemon_backend.mapper.PokemonMapper;
import com.xiaodi.pokemon_backend.service.PokemonService;
import com.xiaodi.pokemon_backend.service.PokemonServiceImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;

@SpringBootTest
public class PokemonServiceTest {
    //声名我们要测试的对象（service）
    private PokemonServiceImpl pokemonService;

    //声明一个假的Mapper
    private PokemonMapper mockMapper;

    //@BeforeEach注解的方法，会在每个@Test方法运行前自动执行
    @BeforeEach
    void setUp(){
        //(关键)创建一个假的Mapper对象（一个不会连接数据库的代理）
        mockMapper = Mockito.mock(PokemonMapper.class);

        //(关键)手动创建Service，并把假的Mapper通过构造函数注入进去
        pokemonService = new PokemonServiceImpl(mockMapper);
    }

    @Test
    void testGetAllPokemon(){
        //1.准备假的测试数据
        Pokemon p1 = new Pokemon("皮卡丘","电");
        Pokemon p2 = new Pokemon("喷火龙","火");
        List<Pokemon> mockList = Arrays.asList(p1,p2);

        //2. 设定假的mapper的行为：当调用它的selectList(null)时，返回我们准备好的假数据
        Mockito.when(mockMapper.selectList(null)).thenReturn(mockList);

        //3,调用我们要测试的方法
        List<Pokemon> result = pokemonService.getAllPokemon();

        //4.验证结果
        System.out.println("从假mapper拿到的精灵数量："+ result.size());
        result.forEach(p-> System.out.println(p.getName()+" - " +p.getType()));
    }

    @Test
    void testAddPokemon(){
        //设点假Mapper的行为
        Mockito.when(mockMapper.insert(Mockito.any(Pokemon.class))).thenReturn(1);

        Pokemon pokemon = pokemonService.addPokemon(new Pokemon("皮卡丘", "电"));

        //3.验证insert方法被调用了1次
        Mockito.verify(mockMapper,Mockito.times(1)).insert(Mockito.any(Pokemon.class));
        System.out.println(pokemon.getName());
    }

    @Test
    void testUpdatePokemon(){
        Mockito.when(mockMapper.updateById(Mockito.any(Pokemon.class))).thenReturn(1);

        Pokemon pokemon = new Pokemon("皮卡丘", "电");
        pokemon.setId(1);
        pokemonService.updatePokById(pokemon);

        Mockito.verify(mockMapper,Mockito.times(1)).updateById(Mockito.any(Pokemon.class));
        System.out.println("修改成功");
    }


    @Test
    void testDeletePokemon(){
        //准备一个测试用的ID
        int testId = 999;
        Mockito.when(mockMapper.deleteById(Mockito.eq(testId))).thenReturn(1);

        boolean success = pokemonService.deletePokemon(testId);
        //Assertions.assertTrue(success);
        Mockito.verify(mockMapper,Mockito.times(1)).deleteById(testId);
        System.out.println("删除成功");
    }

    @Test
    void testGetPokByTrainerId(){
        //1.准备假的测试数据
        Pokemon p1 = new Pokemon("皮卡丘","电");
        Pokemon p2 = new Pokemon("喷火龙","火");
        List<Pokemon> mockList = Arrays.asList(p1,p2);

        //2. 设定假的mapper的行为：当调用它的selectList(null)时，返回我们准备好的假数据
        Mockito.when(mockMapper.selectByTrainerId(Mockito.any(Integer.class))).thenReturn(mockList);



    }

}
