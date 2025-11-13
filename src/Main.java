import Model.AdestradorModel;
import Model.PokedexModel;
import Model.PokemonModel;
import Serializacion.Serial;
import Services.AdestradorService;
import Services.PokedexService;
import Services.PokemonService;
import XML.AdestradorXML;
import XML.LeerXML;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        //instancio los 3 servicios
        AdestradorService adestrador = new AdestradorService();
        PokedexService pokedex = new PokedexService();
        PokemonService pokemon = new PokemonService();

        //Creacion de 2 adestradores
        adestrador.crearAdestrador("Lucía", new Date(2000-5-14));
        adestrador.crearAdestrador("Martiño", new Date(1995-10-23));

        //Pokedex
        pokedex.crearPokedex("Charmander", 8.5, "El inicial de fuego más adorable.");
        pokedex.crearPokedex("Charmeleon", 19.0, "Su segunda evolución, con un gran carácter.");
        pokedex.crearPokedex("Charizard", 90.5, "La forma final, con alas y una poderosa llamarada.");
        pokedex.crearPokedex("Squirtle", 9.0, "Mi primer Pokémon tipo agua.");
        pokedex.crearPokedex("Wartortle", 22.5, "Una evolución elegante con orejas alargadas.");
        pokedex.crearPokedex("Blastoise", 85.5, "El tanque definitivo de agua.");
        pokedex.crearPokedex("Magikarp", 10.0, "Débil, pero con mucho potencial.");
        pokedex.crearPokedex("Gyarados", 235.0, "La recompensa del esfuerzo, un monstruo marino temible.");
        pokedex.crearPokedex("Vulpix", 9.9, "Adorable Pokémon de fuego con seis colas.");
        pokedex.crearPokedex("Ninetales", 19.9, "Elegante y místico, con nueve colas encantadas.");
        pokedex.crearPokedex("Lapras", 220.0, "Un Pokémon amable que transporta a la gente sobre el agua.");
        pokedex.crearPokedex("Moltres", 60.0, "Una de las aves legendarias, símbolo del fuego eterno.");

        // Adestrador1 -> pokemons
        pokemon.crearPokemon("Charmander", new java.util.Date(2019-2-10), 1, 1);
        pokemon.crearPokemon("Charmeleon", new java.util.Date(2020-6-15), 2, 1);
        pokemon.crearPokemon("Charizard", new java.util.Date(2021-3-12), 3, 1);
        pokemon.crearPokemon("Vulpix", new java.util.Date(2018-9-25), 9, 1);
        pokemon.crearPokemon("Ninetales", new java.util.Date(2022-1-5), 10, 1);

        // Adestrador2 -> pokemons
        pokemon.crearPokemon("Squirtle", new java.util.Date(2017-5-20), 4, 2);
        pokemon.crearPokemon("Wartortle", new java.util.Date(2018-7-18), 5, 2);
        pokemon.crearPokemon("Blastoise", new java.util.Date(2019-11-11), 6, 2);
        pokemon.crearPokemon("Magikarp", new java.util.Date(2020-4-9), 7, 2);
        pokemon.crearPokemon("Gyarados", new java.util.Date(2021-12-1), 8, 2);

        //Listar
        System.out.println(" ");
        for (PokemonModel pokemonModel : pokemon.listarPokemon()) {
            System.out.println(pokemonModel);
        }
        System.out.println(" ");
        for (PokedexModel pokedexModel : pokedex.listarPokedex()) {
            System.out.println(pokedexModel);
        }
        System.out.println(" ");
        for (AdestradorModel adestradorModel : adestrador.listarAdestrador()) {
            System.out.println(adestradorModel);
        }
        System.out.println(" ");

        // Serializar
        List<PokedexModel> pokedexSerializar = new ArrayList<>();
        pokedexSerializar.add(pokedex.leerPokedex(1));
        pokedexSerializar.add(pokedex.leerPokedex(2));

        Serial.serializarPokedex(pokedexSerializar);

        // Deserializar
        Serial.deserializar();

        // escribir con xml
        AdestradorXML.XMLAdestrador(adestrador.listarAdestrador());

        // Actualizar Pokedex, Adestrador y Pokemon
        pokedex.actualizarCamposPokedex(1, "Torchic", 12.0, "Pokémon inicial de fuego de Hoenn, reemplazo actualizado.");
        pokedex.actualizarCamposPokedex(2, "Combusken", 34.0, "Segunda evolución, con más energía y actitud.");

        adestrador.actualizarAdestrador(1, "LucíaActualizada", new Date(2001-7-7));
        adestrador.actualizarAdestrador(2, "MartiñoActualizado", new Date(1996-12-3));

        pokemon.actualizarPokemon(1, "Torchic", new java.util.Date(2023-1-1));
        pokemon.actualizarPokemon(2, "Combusken", new java.util.Date(2023-2-2));
        pokemon.actualizarPokemon(3, "Blaziken", new java.util.Date(2023-3-3));
        pokemon.actualizarPokemon(4, "Lapras", new java.util.Date(2023-4-4));

        // Lista de actualizados
        List<PokedexModel> pokedexModels = pokedex.listarPokedex();
        for (PokedexModel pokedexModel : pokedexModels) {
            System.out.println(pokedexModel);
        }

        List<PokemonModel> pokemonModels = pokemon.listarPokemon();
        for (PokemonModel pokemonModel : pokemonModels) {
            System.out.println(pokemonModel);
        }

        List<AdestradorModel> adestradorModels = adestrador.listarAdestrador();
        for (AdestradorModel adestradorModel : adestradorModels) {
            System.out.println(adestradorModel);
        }

        // Recupero datos desde Serialización
        List<PokedexModel> pokedexModels1 = Serial.deserializar();
        for (PokedexModel pokedexModel : pokedexModels1) {
            pokedex.actualizarCamposPokedex(pokedexModel.getId(), pokedexModel.getNome(), pokedexModel.getPeso(), pokedexModel.getMisc());
        }

        // Leer con xml
        LeerXML.leerXML();

    }
}
