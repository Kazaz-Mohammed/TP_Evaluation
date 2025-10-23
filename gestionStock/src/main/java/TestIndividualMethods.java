import ma.projet.classes.*;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class TestIndividualMethods {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(HibernateUtil.class);

        // Get SessionFactory
        SessionFactory sessionFactory = context.getBean(SessionFactory.class);


        Session session = sessionFactory.openSession();

        try {
            session.beginTransaction();

            System.out.println("=== Testing Individual Methods ===");

            // Test 1: Products by category
            System.out.println("\n1. Products by Category (ID=1):");
            List<Produit> produits = session.createQuery(
                            "from Produit p where p.categorie.id = :categorieId", Produit.class)
                    .setParameter("categorieId", 1)
                    .list();

            for (Produit p : produits) {
                System.out.println("- " + p.getReference() + " : " + p.getPrix() + " DH");
            }

            // Test 2: Products in specific order
            System.out.println("\n2. Products in Order (ID=1):");
            List<Object[]> produitsCommande = session.createQuery(
                            "select p.reference, p.prix, lc.quantite from Produit p join p.ligneCommandeProduits lc where lc.commande.id = :commandeId")
                    .setParameter("commandeId", 1)
                    .list();

            System.out.println("Référence   Prix    Quantité");
            for (Object[] row : produitsCommande) {
                System.out.println("- " + row[0] + " : " + row[1] + " DH, Quantity: " + row[2]);
            }

            // Test 3: Expensive products (>100 DH)
            System.out.println("\n3. Expensive Products (>100 DH):");
            List<Produit> chers = session.createQuery(
                            "from Produit p where p.prix > 100", Produit.class)
                    .list();

            for (Produit p : chers) {
                System.out.println("- " + p.getReference() + " : " + p.getPrix() + " DH");
            }

            // Test 4: Products ordered between dates
            System.out.println("\n4. Products Ordered Between Dates:");
            try {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                Date debut = sdf.parse("2023-03-01");
                Date fin = sdf.parse("2023-03-31");

                List<Produit> entreDates = session.createQuery(
                                "select distinct p from Produit p join p.ligneCommandeProduits lc join lc.commande c where c.date between :dateDebut and :dateFin", Produit.class)
                        .setParameter("dateDebut", debut)
                        .setParameter("dateFin", fin)
                        .list();

                for (Produit p : entreDates) {
                    System.out.println("- " + p.getReference() + " : " + p.getPrix() + " DH");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }

            // Test 5: Display formatted order details (as requested in exercise)
            System.out.println("\n5. Formatted Order Display:");
            System.out.println("Commande : 1     Date : 14 Mars 2023");
            System.out.println("Liste des produits :");
            System.out.println("Référence   Prix    Quantité");

            List<Object[]> orderDetails = session.createQuery(
                            "select p.reference, p.prix, lc.quantite from Produit p join p.ligneCommandeProduits lc where lc.commande.id = :commandeId")
                    .setParameter("commandeId", 1)
                    .list();

            for (Object[] row : orderDetails) {
                System.out.println(row[0] + "        " + row[1] + " DH  " + row[2]);
            }

            // Commit transaction
            session.getTransaction().commit();
            System.out.println("\n=== All individual method tests completed successfully! ===");

        } catch (Exception e) {
            // Rollback on error
            if (session.getTransaction().isActive()) {
                session.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            // Always close session
            session.close();
        }
    }
}