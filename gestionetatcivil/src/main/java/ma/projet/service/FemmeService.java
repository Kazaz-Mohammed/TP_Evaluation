package ma.projet.service;

import ma.projet.dao.IDao;
import ma.projet.beans.Femme;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Repository
public class FemmeService implements IDao<Femme> {

    @Autowired
    private SessionFactory sessionFactory;

    @Override
    @Transactional
    public boolean create(Femme femme) {
        Session session = sessionFactory.getCurrentSession();
        session.save(femme);
        return true;
    }

    @Override
    @Transactional
    public boolean delete(Femme femme) {
        Session session = sessionFactory.getCurrentSession();
        session.delete(femme);
        return true;
    }

    @Override
    @Transactional
    public boolean update(Femme femme) {
        Session session = sessionFactory.getCurrentSession();
        session.update(femme);
        return true;
    }

    @Override
    @Transactional
    public Femme findById(int id) {
        Session session = sessionFactory.getCurrentSession();
        return session.get(Femme.class, id);
    }

    @Override
    @Transactional
    public List<Femme> findAll() {
        Session session = sessionFactory.getCurrentSession();
        return session.createQuery("from Femme", Femme.class).list();
    }

    // Custom business methods
    @Transactional
    public int getNombreEnfantsEntreDates(int femmeId, Date dateDebut, Date dateFin) {
        Session session = sessionFactory.getCurrentSession();
        String nativeQuery = "SELECT SUM(m.nbr_enfant) FROM mariage m WHERE m.femme_id = :femmeId AND m.date_debut BETWEEN :dateDebut AND :dateFin";

        Object result = session.createNativeQuery(nativeQuery)
                .setParameter("femmeId", femmeId)
                .setParameter("dateDebut", dateDebut)
                .setParameter("dateFin", dateFin)
                .uniqueResult();

        return result != null ? ((Number) result).intValue() : 0;
    }

    @Transactional
    public List<Femme> findFemmesMarieesAuMoinsDeuxFois() {
        Session session = sessionFactory.getCurrentSession();
        return session.createQuery("select f from Femme f where (select count(m) from Mariage m where m.femme.id = f.id) >= 2", Femme.class).list();
    }

    @Transactional
    public int getNombreHommesMariesQuatreFemmesEntreDates(Date dateDebut, Date dateFin) {
        Session session = sessionFactory.getCurrentSession();

        // Using HQL instead of Criteria API for simplicity
        String hql = "select count(distinct h) from Homme h where h.id in " +
                "(select m.homme.id from Mariage m where m.dateDebut between :dateDebut and :dateFin " +
                "group by m.homme.id having count(m) >= 4)";

        Long result = (Long) session.createQuery(hql)
                .setParameter("dateDebut", dateDebut)
                .setParameter("dateFin", dateFin)
                .uniqueResult();

        return result != null ? result.intValue() : 0;
    }

    @Transactional
    public Femme findFemmeLaPlusAgee() {
        Session session = sessionFactory.getCurrentSession();
        return session.createQuery("from Femme f order by f.dateNaissance asc", Femme.class)
                .setMaxResults(1)
                .uniqueResult();
    }
}