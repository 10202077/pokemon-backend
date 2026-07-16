package com.xiaodi.pokemon_backend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xiaodi.pokemon_backend.entity.Pokemon;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface PokemonMapper extends BaseMapper<Pokemon> {

    //根据属性查询宝可梦
    List<Pokemon> selectByType(@Param("type") String type);

    //根据名字查询宝可梦
    List<Pokemon> selectByName(@Param("name") String name);

    //根据ID查询单只宝可梦
    List<Pokemon> selectById(@Param("id") int id);

    //分页查询
    List<Pokemon> selectByPage(@Param("offset") int offset,@Param("size") int size);

    //按训练师id查询他的精灵
    List<Pokemon> selectByTrainerOwnPok(@Param("id") int id);

    //按照训练师id查看精灵
    List<Pokemon> selectByTrainerId(@Param("id") int id);

}
