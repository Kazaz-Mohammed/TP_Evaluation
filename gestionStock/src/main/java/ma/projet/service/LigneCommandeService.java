package ma.projet.service;

import ma.projet.dao.IDao;
import ma.projet.classes.LigneCommandeProduit;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public class LigneCommandeService implements IDao<LigneCommandeProduit> {

    @Autowired
    private SessionFactory sessionFactory;

    @Override
    @Transactional
    public boolean create(LigneCommandeProduit ligneCommande) {
        Session session = sessionFactory.getCurrentSession();
        session.save(ligneCommande);
        return true;
    }

    @Override
    @Transactional
    public boolean delete(LigneCommandeProduit ligneCommande) {
        Session session = sessionFactory.getCurrentSession();
        session.delete(ligneCommande);
        return true;
    }

    @Override
    @Transactional
    public boolean update(LigneCommandeProduit ligneCommande) {
        Session session = sessionFactory.getCurrentSession();
        session.update(ligneCommande);
        return true;
    }

    @Override
    @Transactional
    public LigneCommandeProduit findById(int id) {
        Session session = sessionFactory.getCurrentSession();
        return session.get(LigneCommandeProduit.class, id);
    }

    @Override
    @Transactional
    public List<LigneCommandeProduit> findAll() {
        Session session = sessionFactory.getCurrentSession();
        return session.createQuery("from LigneCommandeProduit", LigneCommandeProduit.class).list();
    }
}