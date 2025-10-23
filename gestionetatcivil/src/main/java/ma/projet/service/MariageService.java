package ma.projet.service;

import ma.projet.dao.IDao;
import ma.projet.beans.Mariage;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public class MariageService implements IDao<Mariage> {

    @Autowired
    private SessionFactory sessionFactory;

    @Override
    @Transactional
    public boolean create(Mariage mariage) {
        Session session = sessionFactory.getCurrentSession();
        session.save(mariage);
        return true;
    }

    @Override
    @Transactional
    public boolean delete(Mariage mariage) {
        Session session = sessionFactory.getCurrentSession();
        session.delete(mariage);
        return true;
    }

    @Override
    @Transactional
    public boolean update(Mariage mariage) {
        Session session = sessionFactory.getCurrentSession();
        session.update(mariage);
        return true;
    }

    @Override
    @Transactional
    public Mariage findById(int id) {
        Session session = sessionFactory.getCurrentSession();
        return session.get(Mariage.class, id);
    }

    @Override
    @Transactional
    public List<Mariage> findAll() {
        Session session = sessionFactory.getCurrentSession();
        return session.createQuery("from Mariage", Mariage.class).list();
    }
}