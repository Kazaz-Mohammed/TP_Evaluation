package ma.projet.service;

import ma.projet.dao.IDao;
import ma.projet.beans.Homme;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Repository
public class HommeService implements IDao<Homme> {

    @Autowired
    private SessionFactory sessionFactory;

    @Override
    @Transactional
    public boolean create(Homme homme) {
        Session session = sessionFactory.getCurrentSession();
        session.save(homme);
        return true;
    }

    @Override
    @Transactional
    public boolean delete(Homme homme) {
        Session session = sessionFactory.getCurrentSession();
        session.delete(homme);
        return true;
    }

    @Override
    @Transactional
    public boolean update(Homme homme) {
        Session session = sessionFactory.getCurrentSession();
        session.update(homme);
        return true;
    }

    @Override
    @Transactional
    public Homme findById(int id) {
        Session session = sessionFactory.getCurrentSession();
        return session.get(Homme.class, id);
    }

    @Override
    @Transactional
    public List<Homme> findAll() {
        Session session = sessionFactory.getCurrentSession();
        return session.createQuery("from Homme", Homme.class).list();
    }

    // Custom business methods
    @Transactional
    public List<Object[]> findEpousesEntreDates(int hommeId, Date dateDebut, Date dateFin) {
        Session session = sessionFactory.getCurrentSession();
        return session.createQuery("select f.nom, f.prenom, m.dateDebut, m.dateFin, m.nbrEnfant from Femme f join Mariage m on f.id = m.femme.id where m.homme.id = :hommeId and m.dateDebut between :dateDebut and :dateFin")
                .setParameter("hommeId", hommeId)
                .setParameter("dateDebut", dateDebut)
                .setParameter("dateFin", dateFin)
                .list();
    }

    @Transactional
    public List<Object[]> findMariagesAvecDetails(int hommeId) {
        Session session = sessionFactory.getCurrentSession();
        return session.createQuery("select f.nom, f.prenom, m.dateDebut, m.dateFin, m.nbrEnfant from Femme f join Mariage m on f.id = m.femme.id where m.homme.id = :hommeId order by m.dateDebut")
                .setParameter("hommeId", hommeId)
                .list();
    }
}