package ma.projet.service;

import ma.projet.dao.IDao;
import ma.projet.classes.Commande;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public class CommandeService implements IDao<Commande> {

    @Autowired
    private SessionFactory sessionFactory;

    @Override
    @Transactional
    public boolean create(Commande commande) {
        Session session = sessionFactory.getCurrentSession();
        session.save(commande);
        return true;
    }

    @Override
    @Transactional
    public boolean delete(Commande commande) {
        Session session = sessionFactory.getCurrentSession();
        session.delete(commande);
        return true;
    }

    @Override
    @Transactional
    public boolean update(Commande commande) {
        Session session = sessionFactory.getCurrentSession();
        session.update(commande);
        return true;
    }

    @Override
    @Transactional
    public Commande findById(int id) {
        Session session = sessionFactory.getCurrentSession();
        return session.get(Commande.class, id);
    }

    @Override
    @Transactional
    public List<Commande> findAll() {
        Session session = sessionFactory.getCurrentSession();
        return session.createQuery("from Commande", Commande.class).list();
    }
}