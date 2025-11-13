package Services;

import Config.HibernateConfig;
import Model.AdestradorModel;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.sql.Date;
import java.util.List;

public class AdestradorService {

    //Crear
    public void crearAdestrador(String nome, Date nacemento ) {
        try (Session session = HibernateConfig.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            AdestradorModel adestradorModel = new AdestradorModel();
            adestradorModel.setNacemento(nacemento);
            adestradorModel.setNome(nome);
            session.save(adestradorModel);
            transaction.commit();
        } catch (Exception e) {
            System.out.println("Error al crear adestrador: " + e.getMessage());
        }
    }


    //Leer
    public AdestradorModel lerAdestrador(int id) {
        try (Session session = HibernateConfig.getSessionFactory().openSession()) {
            return session.get(AdestradorModel.class, id);
        } catch (Exception e) {
            System.out.println("Error al leer el Adestrador: " + e.getMessage());
            return null;
        }
    }

   //Actualizar 1
    public void actualizarAdestrador(int id, String nome, Date nacemento) {
        try (Session session = HibernateConfig.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            AdestradorModel adestrador = session.get(AdestradorModel.class, id);
            if (adestrador != null) {
                adestrador.setNome(nome);
                adestrador.setNacemento(nacemento);
                session.update(adestrador);
            } else {
                System.out.println("Adestrador no encontrado");
            }
            transaction.commit();
        } catch (Exception e) {
            System.out.println("Error al actualizar el Adestrador: " + e.getMessage());
        }
    }

    //Actualizar 2
    public void actualizarAdestador(AdestradorModel adestrador) {
        try (Session session = HibernateConfig.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            session.update(adestrador);
            transaction.commit();
        } catch (Exception e) {
            System.out.println("Error al actualizar el adestrador: " + e.getMessage());
        }
    }

    //Eliminar
    public void eliminarAdestrador(int id) {
        try (Session session = HibernateConfig.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            AdestradorModel adestradorModel = session.get(AdestradorModel.class, id);
            if (adestradorModel != null) {
                session.delete(adestradorModel);
            } else {
                System.out.println("No se encontró Adestrador para eliminar");
            }
            transaction.commit();
        } catch (Exception e) {
            System.out.println("Error al eliminar adestrador: " + e.getMessage());
        }
    }

    //Listar
    public List<AdestradorModel> listarAdestrador() {
        try (Session session = HibernateConfig.getSessionFactory().openSession()) {
            return session.createQuery("from AdestradorModel", AdestradorModel.class).getResultList();
        } catch (Exception e) {
            System.out.println("Erro al listar adestradores: " + e.getMessage());
            return null;
        }
    }
}