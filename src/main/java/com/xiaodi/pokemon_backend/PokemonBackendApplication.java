package com.xiaodi.pokemon_backend;

import com.xiaodi.pokemon_backend.service.PokemonService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class PokemonBackendApplication {

	public static void main(String[] args) {

		ConfigurableApplicationContext context = SpringApplication.run(PokemonBackendApplication.class, args);
		PokemonService pokemonService = context.getBean(PokemonService.class);
		System.out.println("从容器中拿到的Service对象："+ pokemonService);
		System.out.println("它的类名是："+pokemonService.getClass().getName());
	}
}
