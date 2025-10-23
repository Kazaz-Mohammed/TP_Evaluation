package ma.projet.service;

import ma.projet.dao.IDao;
import ma.projet.classes.Projet;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Repository
public class ProjetService implements IDao<Projet> {

    @Autowired
    private SessionFactory sessionFactory;

    @Override
    @Transactional
    public boolean create(Projet projet) {
        Session session = sessionFactory.getCurrentSession();
        session.save(projet);
        return true;
    }

    @Override
    @Transactional
    public boolean delete(Projet projet) {
        Session session = sessionFactory.getCurrentSession();
        session.delete(projet);
        return true;
    }

    @Override
    @Transactional
    public boolean update(Projet projet) {
        Session session = sessionFactory.getCurrentSession();
        session.update(projet);
        return true;
    }

    @Override
    @Transactional
    public Projet findById(int id) {
        Session session = sessionFactory.getCurrentSession();
        return session.get(Projet.class, id);
    }

    @Override
    @Transactional
    public List<Projet> findAll() {
        Session session = sessionFactory.getCurrentSession();
        return session.createQuery("from Projet", Projet.class).list();
    }

    // Custom business methods
    @Transactional
    public List<Projet> findTachesPlanifiees(int projetId) {
        Session session = sessionFactory.getCurrentSession();
        return session.createQuery("from Tache t where t.projet.id = :projetId", Projet.class)
                .setParameter("projetId", projetId)
                .list();
    }

    @Transactional
    public List<Object[]> findTachesRealiseesAvecDatesReelles(int projetId) {
        Session session = sessionFactory.getCurrentSession();
        return session.createQuery("select t.id, t.nom, et.dateDebutReelle, et.dateFinReelle from Tache t join EmployeTache et on t.id = et.tache.id where t.projet.id = :projetId")
                .setParameter("projetId", projetId)
                .list();
    }
}