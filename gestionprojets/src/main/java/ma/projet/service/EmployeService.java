package ma.projet.service;

import ma.projet.classes.Projet;
import ma.projet.dao.IDao;
import ma.projet.classes.Employe;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public class EmployeService implements IDao<Employe> {

    @Autowired
    private SessionFactory sessionFactory;

    @Override
    @Transactional
    public boolean create(Employe employe) {
        Session session = sessionFactory.getCurrentSession();
        session.save(employe);
        return true;
    }

    @Override
    @Transactional
    public boolean delete(Employe employe) {
        Session session = sessionFactory.getCurrentSession();
        session.delete(employe);
        return true;
    }

    @Override
    @Transactional
    public boolean update(Employe employe) {
        Session session = sessionFactory.getCurrentSession();
        session.update(employe);
        return true;
    }

    @Override
    @Transactional
    public Employe findById(int id) {
        Session session = sessionFactory.getCurrentSession();
        return session.get(Employe.class, id);
    }

    @Override
    @Transactional
    public List<Employe> findAll() {
        Session session = sessionFactory.getCurrentSession();
        return session.createQuery("from Employe", Employe.class).list();
    }

    // Custom business methods
    @Transactional
    public List<Object[]> findTachesRealiseesParEmploye(int employeId) {
        Session session = sessionFactory.getCurrentSession();
        return session.createQuery("select t.id, t.nom, et.dateDebutReelle, et.dateFinReelle from Tache t join EmployeTache et on t.id = et.tache.id where et.employe.id = :employeId")
                .setParameter("employeId", employeId)
                .list();
    }

    @Transactional
    public List<Projet> findProjetsGeresParEmploye(int employeId) {
        Session session = sessionFactory.getCurrentSession();
        return session.createQuery("from Projet p where p.chefProjet.id = :employeId", Projet.class)
                .setParameter("employeId", employeId)
                .list();
    }
}