package com.example.labouno_ncapas.component;
import com.example.labouno_ncapas.domain.model.Pokemon;
import com.example.labouno_ncapas.service.PokemonService;
import org.springframework.stereotype.Component;
import jakarta.annotation.PostConstruct;

import java.util.List;

@Component
public class PokemonRunner {

    private final PokemonService pokemonService;

    public PokemonRunner(PokemonService pokemonService) {
        this.pokemonService = pokemonService;
    }

    @PostConstruct
    public void ejecutar() {

        //hacer por tipo
        System.out.println("=======================================");
        System.out.println("  Pokémon de tipo: Fuego");
        System.out.println("=======================================");
        imprimirLista(pokemonService.filtrarPorTipo("Fuego"));

        //hacer por zona
        System.out.println("=======================================");
        System.out.println("  Pokémon encontrados en: Bosque");
        System.out.println("=======================================");
        imprimirLista(pokemonService.filtrarPorZona("Bosque"));

        //hacer por debilidad
        System.out.println("=======================================");
        System.out.println("  Pokémon con debilidad a: Tierra");
        System.out.println("=======================================");
        imprimirLista(pokemonService.filtrarPorDebilidad("Tierra"));
    }

    private void imprimirLista(List<Pokemon> lista) {
        if (lista.isEmpty()) {
            System.out.println("[PKMN] No se encontraron resultados.");
        } else {
            for (Pokemon p : lista) {
                String debilidades = String.join(", ", p.getDebilidades());
                System.out.printf("[PKMN] Nombre: %s | Tipo: %s | Debilidades: %s%n",
                        p.getNombre(), p.getTipo(), debilidades);
            }
        }
        System.out.println();
    }
}
