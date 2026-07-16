package com.xiaodi.pokemon_backend.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

@TableName("pokemon_list")  // 指定对应的数据库表名
public class Pokemon {
    public Pokemon(){};

    public Pokemon(String name, String type) {
        this.name = name;
        this.type = type;
    }

    @TableId(type = IdType.AUTO)  // 指定id是主键，且自动递增
    private Integer id;

    @NotBlank(message = "精灵名字不能为空")
    private String name;

    @NotBlank(message = "精灵属性不能为空")
    @Pattern(regexp = "火|水|草|电|超能力|恶|幽灵|妖精|龙|格斗|岩|冰|虫|毒|飞|地面|钢",message = "属性不合法")
    private String type;

    // 必须提供getter和setter方法（IDEA可以用快捷键 Alt+Insert 自动生成）
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
}