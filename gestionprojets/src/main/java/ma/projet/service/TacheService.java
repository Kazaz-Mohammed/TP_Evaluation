package ma.projet.service;

import ma.projet.dao.IDao;
import ma.projet.classes.Tache;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Repository
public class TacheService implements IDao<Tache> {

    @Autowired
    private SessionFactory sessionFactory;

    @Override
    @Transactional
    public boolean create(Tache tache) {
        Session session = sessionFactory.getCurrentSession();
        session.save(tache);
        return true;
    }

    @Override
    @Transactional
    public boolean delete(Tache tache) {
        Session session = sessionFactory.getCurrentSession();
        session.delete(tache);
        return true;
    }

    @Override
    @Transactional
    public boolean update(Tache tache) {
        Session session = sessionFactory.getCurrentSession();
        session.update(tache);
        return true;
    }

    @Override
    @Transactional
    public Tache findById(int id) {
        Session session = sessionFactory.getCurrentSession();
        return session.get(Tache.class, id);
    }

    @Override
    @Transactional
    public List<Tache> findAll() {
        Session session = sessionFactory.getCurrentSession();
        return session.createQuery("from Tache", Tache.class).list();
    }

    // Custom business methods
    @Transactional
    public List<Tache> findTachesChere() {
        Session session = sessionFactory.getCurrentSession();
        return session.createQuery("from Tache t where t.prix > 1000", Tache.class).list();
    }

    @Transactional
    public List<Tache> findTachesRealiseesEntreDates(Date dateDebut, Date dateFin) {
        Session session = sessionFactory.getCurrentSession();
        return session.createQuery("select distinct t from Tache t join EmployeTache et on t.id = et.tache.id where et.dateDebutReelle between :dateDebut and :dateFin", Tache.class)
                .setParameter("dateDebut", dateDebut)
                .setParameter("dateFin", dateFin)
                .list();
    }
}