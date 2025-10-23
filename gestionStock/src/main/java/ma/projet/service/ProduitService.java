package ma.projet.service;

import ma.projet.dao.IDao;
import ma.projet.classes.Produit;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Repository
public class ProduitService implements IDao<Produit> {

    @Autowired
    private SessionFactory sessionFactory;

    @Override
    @Transactional
    public boolean create(Produit produit) {
        Session session = sessionFactory.getCurrentSession();
        session.save(produit);
        return true;
    }

    @Override
    @Transactional
    public boolean delete(Produit produit) {
        Session session = sessionFactory.getCurrentSession();
        session.delete(produit);
        return true;
    }

    @Override
    @Transactional
    public boolean update(Produit produit) {
        Session session = sessionFactory.getCurrentSession();
        session.update(produit);
        return true;
    }

    @Override
    @Transactional
    public Produit findById(int id) {
        Session session = sessionFactory.getCurrentSession();
        return session.get(Produit.class, id);
    }

    @Override
    @Transactional
    public List<Produit> findAll() {
        Session session = sessionFactory.getCurrentSession();
        return session.createQuery("from Produit", Produit.class).list();
    }

    // Custom business methods
    @Transactional
    public List<Produit> findByCategorie(int categorieId) {
        Session session = sessionFactory.getCurrentSession();
        return session.createQuery("from Produit p where p.categorie.id = :categorieId", Produit.class)
                .setParameter("categorieId", categorieId)
                .list();
    }

    @Transactional
    public List<Produit> findProduitsCommandesEntreDates(Date dateDebut, Date dateFin) {
        Session session = sessionFactory.getCurrentSession();
        return session.createQuery("select distinct p from Produit p join p.ligneCommandes lc join lc.commande c where c.date between :dateDebut and :dateFin", Produit.class)
                .setParameter("dateDebut", dateDebut)
                .setParameter("dateFin", dateFin)
                .list();
    }

    @Transactional
    public List<Object[]> findProduitsDansCommande(int commandeId) {
        Session session = sessionFactory.getCurrentSession();
        return session.createQuery("select p.reference, p.prix, lc.quantite from Produit p join p.ligneCommandes lc where lc.commande.id = :commandeId")
                .setParameter("commandeId", commandeId)
                .list();
    }

    @Transactional
    public List<Produit> findProduitsChers() {
        Session session = sessionFactory.getCurrentSession();
        return session.createQuery("from Produit p where p.prix > 100", Produit.class).list();
    }
}