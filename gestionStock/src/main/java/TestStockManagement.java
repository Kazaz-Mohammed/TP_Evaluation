import ma.projet.dao.IDao;
import ma.projet.classes.*;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import ma.projet.util.HibernateUtil;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class TestStockManagement {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(HibernateUtil.class);


        @SuppressWarnings("unchecked")
        IDao<Categorie> categorieDao = (IDao<Categorie>) context.getBean("categorieService");

        @SuppressWarnings("unchecked")
        IDao<Produit> produitDao = (IDao<Produit>) context.getBean("produitService");

        @SuppressWarnings("unchecked")
        IDao<Commande> commandeDao = (IDao<Commande>) context.getBean("commandeService");

        @SuppressWarnings("unchecked")
        IDao<LigneCommandeProduit> ligneCommandeDao = (IDao<LigneCommandeProduit>) context.getBean("ligneCommandeService");

        // Test 1: Create categories
        System.out.println("=== Test 1: Creating Categories ===");
        Categorie cat1 = new Categorie("CAT001", "Ordinateurs");
        Categorie cat2 = new Categorie("CAT002", "Accessoires");

        categorieDao.create(cat1);
        categorieDao.create(cat2);
        System.out.println("Categories created successfully!");

        // Test 2: Create products
        System.out.println("\n=== Test 2: Creating Products ===");
        Produit prod1 = new Produit("ES12", 120.0f, cat1);
        Produit prod2 = new Produit("ZR85", 100.0f, cat2);
        Produit prod3 = new Produit("EE85", 200.0f, cat1);

        produitDao.create(prod1);
        produitDao.create(prod2);
        produitDao.create(prod3);
        System.out.println("Products created successfully!");

        // Test 3: Create orders
        System.out.println("\n=== Test 3: Creating Orders ===");
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        try {
            Commande cmd1 = new Commande(sdf.parse("2023-03-14"));
            Commande cmd2 = new Commande(sdf.parse("2023-03-15"));

            commandeDao.create(cmd1);
            commandeDao.create(cmd2);
            System.out.println("Orders created successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Test 4: Create order lines
        System.out.println("\n=== Test 4: Creating Order Lines ===");
        Commande cmd1 = commandeDao.findById(1);
        Commande cmd2 = commandeDao.findById(2);

        LigneCommandeProduit lcp1 = new LigneCommandeProduit(7, prod1, cmd1);
        LigneCommandeProduit lcp2 = new LigneCommandeProduit(14, prod2, cmd1);
        LigneCommandeProduit lcp3 = new LigneCommandeProduit(5, prod3, cmd1);
        LigneCommandeProduit lcp4 = new LigneCommandeProduit(3, prod1, cmd2);

        ligneCommandeDao.create(lcp1);
        ligneCommandeDao.create(lcp2);
        ligneCommandeDao.create(lcp3);
        ligneCommandeDao.create(lcp4);
        System.out.println("Order lines created successfully!");

        // Test 5: Display all products (basic test)
        System.out.println("\n=== Test 5: All Products ===");
        List<Produit> allProducts = produitDao.findAll();
        System.out.println("All products:");
        for (Produit p : allProducts) {
            System.out.println("- " + p.getReference() + " : " + p.getPrix() + " DH");
        }

        // Test 6: Display all categories
        System.out.println("\n=== Test 6: All Categories ===");
        List<Categorie> allCategories = categorieDao.findAll();
        System.out.println("All categories:");
        for (Categorie c : allCategories) {
            System.out.println("- " + c.getCode() + " : " + c.getLibelle());
        }

        // Test 7: Display all orders
        System.out.println("\n=== Test 7: All Orders ===");
        List<Commande> allOrders = commandeDao.findAll();
        System.out.println("All orders:");
        for (Commande c : allOrders) {
            System.out.println("- Order ID: " + c.getId() + ", Date: " + c.getDate());
        }

        // Test 8: Display all order lines
        System.out.println("\n=== Test 8: All Order Lines ===");
        List<LigneCommandeProduit> allOrderLines = ligneCommandeDao.findAll();
        System.out.println("All order lines:");
        for (LigneCommandeProduit lcp : allOrderLines) {
            System.out.println("- Product: " + lcp.getProduit().getReference() +
                    ", Quantity: " + lcp.getQuantite() +
                    ", Order ID: " + lcp.getCommande().getId());
        }

        System.out.println("\n=== All tests completed successfully! ===");
    }
}