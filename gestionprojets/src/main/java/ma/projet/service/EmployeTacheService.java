package ma.projet.service;

import ma.projet.dao.IDao;
import ma.projet.classes.EmployeTache;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public class EmployeTacheService implements IDao<EmployeTache> {

    @Autowired
    private SessionFactory sessionFactory;

    @Override
    @Transactional
    public boolean create(EmployeTache employeTache) {
        Session session = sessionFactory.getCurrentSession();
        session.save(employeTache);
        return true;
    }

    @Override
    @Transactional
    public boolean delete(EmployeTache employeTache) {
        Session session = sessionFactory.getCurrentSession();
        session.delete(employeTache);
        return true;
    }

    @Override
    @Transactional
    public boolean update(EmployeTache employeTache) {
        Session session = sessionFactory.getCurrentSession();
        session.update(employeTache);
        return true;
    }

    @Override
    @Transactional
    public EmployeTache findById(int id) {
        Session session = sessionFactory.getCurrentSession();
        return session.get(EmployeTache.class, id);
    }

    @Override
    @Transactional
    public List<EmployeTache> findAll() {
        Session session = sessionFactory.getCurrentSession();
        return session.createQuery("from EmployeTache", EmployeTache.class).list();
    }
}