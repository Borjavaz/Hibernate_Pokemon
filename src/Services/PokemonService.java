package Services;

import Config.HibernateConfig;
import Model.AdestradorModel;
import Model.PokedexModel;
import Model.PokemonModel;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.Date;
import java.util.List;

public class PokemonService {

    //Crear
    public void crearPokemon(String nome, Date nacemento, int pokedexentry, int adestrador) {
        try (Session session = HibernateConfig.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            PokemonModel pokemonModel = new PokemonModel();

            AdestradorModel adestradorModel = new AdestradorService().lerAdestrador(adestrador);
            PokedexModel pokedexModel = new PokedexService().leerPokedex(pokedexentry);

            pokemonModel.setNome(nome);
            pokemonModel.setNacemento(nacemento);
            pokemonModel.setPokedexentry(pokedexModel);
            pokemonModel.setAdestrador(adestradorModel);
            session.save(pokemonModel);
            transaction.commit();
        } catch (Exception e) {
            System.out.println("Error al crear pokemon: " + e.getMessage());
        }
    }

    //Leer
    public PokemonModel leerPokemon(int id) {
        try (Session session = HibernateConfig.getSessionFactory().openSession()) {
            return session.get(PokemonModel.class, id);
        } catch (Exception e) {
            System.out.println("Error al leer el pokemon: " + e.getMessage());
            return null;
        }
    }

    //Actualizar
    public void actualizarPokemon(int id,String novoNome, Date novoNacemento) {
        try (Session session = HibernateConfig.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();

            // Obtener la entrada por id
            PokemonModel pokemon = session.get(PokemonModel.class, id);

            if (pokemon != null) {
                pokemon.setNome(novoNome);
                pokemon.setNacemento(novoNacemento);
                session.update(pokemon);
            }
            transaction.commit();
        } catch (Exception e) {
            System.out.println("Error al actualizar pokemon: " + e.getMessage());
        }
    }

    //Eliminar
    public void eliminarPokemon(int id) {
        try (Session session = HibernateConfig.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            PokemonModel pokemonModel = session.get(PokemonModel.class, id);
            if (pokemonModel != null) {
                session.delete(pokemonModel);
            } else {
                System.out.println("No se encontró el pokemon, para borrar");
            }
            transaction.commit();
        } catch (Exception e) {
            System.out.println("Error al eliminar pokemon: " + e.getMessage());
        }
    }

    //Listar
    public List<PokemonModel> listarPokemon() {
        try (Session session = HibernateConfig.getSessionFactory().openSession()) {
            return session.createQuery("from PokemonModel", PokemonModel.class).getResultList();
        } catch (Exception e) {
            System.out.println("Error al listar los pokemons: " + e.getMessage());
            return null;
        }
    }
}