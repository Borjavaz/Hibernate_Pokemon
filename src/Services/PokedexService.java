package Services;

import Config.HibernateConfig;
import Model.PokedexModel;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.io.Serializable;
import java.util.List;

public class PokedexService implements Serializable {

    //Crear
    public void crearPokedex(String nome, double peso, String misc ) {
        try (Session session = HibernateConfig.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            PokedexModel pokedexModel = new PokedexModel();
            pokedexModel.setNome(nome);
            pokedexModel.setMisc(misc);
            pokedexModel.setPeso(peso);
            session.save(pokedexModel);
            transaction.commit();
        } catch (Exception e) {
            System.out.println("Error al crear en pokedex: " + e.getMessage());
        }
    }

    //Leer
    public PokedexModel leerPokedex(int id) {
        try (Session session = HibernateConfig.getSessionFactory().openSession()) {
            return session.get(PokedexModel.class, id);
        } catch (Exception e) {
            System.out.println("Erro ao ler o pokedex: " + e.getMessage());
            return null;
        }
    }

   //Actualizar
    public void actualizarCamposPokedex(int id, String nuevoNombre, double nuevoPeso, String nuevoMisc) {
        try (Session session = HibernateConfig.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();

            // Obtener la entrada por id
            PokedexModel pokedex = session.get(PokedexModel.class, id);

            // Cambiar campos
            if (pokedex != null) {
                pokedex.setNome(nuevoNombre);
                pokedex.setPeso(nuevoPeso);
                pokedex.setMisc(nuevoMisc);
                // Hibernate actualiza los cambios
                session.update(pokedex);
            }

            transaction.commit();
        } catch (Exception e) {
            System.out.println("Error al actualizar la pokedex: " + e.getMessage());
        }
    }

    //Eliminar
    public void eliminarPokedex(int id) {
        try (Session session = HibernateConfig.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            PokedexModel pokedexModel = session.get(PokedexModel.class, id);
            if (pokedexModel != null) {
                session.delete(pokedexModel);
            } else {
                System.out.println("No se encontro la pokedex");
            }
            transaction.commit();
        } catch (Exception e) {
            System.out.println("Error al eliminar de la pokedex: " + e.getMessage());
        }
    }

    //Listar
    public List<PokedexModel> listarPokedex() {
        try (Session session = HibernateConfig.getSessionFactory().openSession()) {
            return session.createQuery("from PokedexModel", PokedexModel.class).getResultList();
        } catch (Exception e) {
            System.out.println("Error al listar las pokedex: " + e.getMessage());
            return null;
        }
    }
}