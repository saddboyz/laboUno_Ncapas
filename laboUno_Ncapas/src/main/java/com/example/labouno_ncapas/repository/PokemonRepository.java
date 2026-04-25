package com.example.labouno_ncapas.repository;
import com.example.labouno_ncapas.domain.model.Pokemon;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class PokemonRepository {

    public List<Pokemon> obtenerTodos() {
        return List.of(
            new Pokemon("Charmander", "Fuego",
                List.of("Agua", "Roca", "Tierra"),
                List.of("Cueva", "Montaña"),
                "Kanto"),

            new Pokemon("Charmeleon", "Fuego",
                List.of("Agua", "Roca", "Tierra"),
                List.of("Cueva", "Montaña"),
                "Kanto"),

            new Pokemon("Squirtle", "Agua",
                List.of("Planta", "Eléctrico"),
                List.of("Lago", "Mar"),
                "Kanto"),

            new Pokemon("Wartortle", "Agua",
                List.of("Planta", "Eléctrico"),
                List.of("Lago", "Mar"),
                "Kanto"),

            new Pokemon("Bulbasaur", "Planta",
                List.of("Fuego", "Hielo", "Veneno", "Volador"),
                List.of("Bosque", "Hierba Alta"),
                "Kanto"),

            new Pokemon("Ivysaur", "Planta",
                List.of("Fuego", "Hielo", "Veneno", "Volador"),
                List.of("Bosque", "Hierba Alta"),
                "Kanto"),

            new Pokemon("Pikachu", "Eléctrico",
                List.of("Tierra"),
                List.of("Bosque", "Hierba Alta"),
                "Kanto"),

            new Pokemon("Raichu", "Eléctrico",
                List.of("Tierra"),
                List.of("Bosque", "Hierba Alta"),
                "Kanto"),

            new Pokemon("Geodude", "Roca",
                List.of("Agua", "Planta", "Lucha", "Tierra", "Acero"),
                List.of("Cueva", "Montaña"),
                "Kanto"),

            new Pokemon("Psyduck", "Agua",
                List.of("Planta", "Eléctrico"),
                List.of("Lago", "Mar"),
                "Kanto"),

            new Pokemon("Chikorita", "Planta",
                List.of("Fuego", "Hielo", "Veneno", "Volador"),
                List.of("Hierba Alta", "Bosque"),
                "Johto"),

            new Pokemon("Cyndaquil", "Fuego",
                List.of("Agua", "Roca", "Tierra"),
                List.of("Hierba Alta", "Cueva"),
                "Johto"),

            new Pokemon("Totodile", "Agua",
                List.of("Planta", "Eléctrico"),
                List.of("Lago", "Mar"),
                "Johto"),

            new Pokemon("Mareep", "Eléctrico",
                List.of("Tierra"),
                List.of("Hierba Alta"),
                "Johto"),

            new Pokemon("Treecko", "Planta",
                List.of("Fuego", "Hielo", "Veneno", "Volador"),
                List.of("Bosque"),
                "Hoenn"),

            new Pokemon("Torchic", "Fuego",
                List.of("Agua", "Roca", "Tierra"),
                List.of("Hierba Alta"),
                "Hoenn"),

            new Pokemon("Mudkip", "Agua",
                List.of("Planta", "Eléctrico"),
                List.of("Lago", "Mar"),
                "Hoenn"),

            new Pokemon("Zubat", "Veneno",
                List.of("Tierra", "Roca", "Psíquico"),
                List.of("Cueva"),
                "Kanto"),

            new Pokemon("Tentacool", "Agua",
                List.of("Planta", "Eléctrico"),
                List.of("Mar"),
                "Kanto"),

            new Pokemon("Magikarp", "Agua",
                List.of("Planta", "Eléctrico"),
                List.of("Lago", "Mar"),
                "Kanto")
        );
    }
}
