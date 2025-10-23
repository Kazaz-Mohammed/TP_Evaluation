import ma.projet.dao.IDao;
import ma.projet.classes.*;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import ma.projet.util.HibernateUtil;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class TestProjectManagement {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(HibernateUtil.class);

        // Get service beans using teacher's pattern
        @SuppressWarnings("unchecked")
        IDao<Employe> employeDao = (IDao<Employe>) context.getBean("employeService");

        @SuppressWarnings("unchecked")
        IDao<Projet> projetDao = (IDao<Projet>) context.getBean("projetService");

        @SuppressWarnings("unchecked")
        IDao<Tache> tacheDao = (IDao<Tache>) context.getBean("tacheService");

        @SuppressWarnings("unchecked")
        IDao<EmployeTache> employeTacheDao = (IDao<EmployeTache>) context.getBean("employeTacheService");

        // Test 1: Create employees
        System.out.println("=== Test 1: Creating Employees ===");
        Employe emp1 = new Employe("Dupont", "Jean", "0123456789");
        Employe emp2 = new Employe("Martin", "Marie", "0987654321");
        Employe emp3 = new Employe("Bernard", "Pierre", "0555666777");

        employeDao.create(emp1);
        employeDao.create(emp2);
        employeDao.create(emp3);
        System.out.println("Employees created successfully!");

        // Test 2: Create projects
        System.out.println("\n=== Test 2: Creating Projects ===");
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        try {
            Projet proj1 = new Projet("Gestion de stock", sdf.parse("2013-01-14"), sdf.parse("2013-06-14"), emp1);
            Projet proj2 = new Projet("Site web e-commerce", sdf.parse("2013-02-01"), sdf.parse("2013-08-01"), emp2);

            projetDao.create(proj1);
            projetDao.create(proj2);
            System.out.println("Projects created successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Test 3: Create tasks
        System.out.println("\n=== Test 3: Creating Tasks ===");
        try {
            Projet proj1 = projetDao.findById(1);
            Projet proj2 = projetDao.findById(2);

            Tache tache1 = new Tache("Analyse", sdf.parse("2013-01-15"), sdf.parse("2013-02-15"), 1500.0, proj1);
            Tache tache2 = new Tache("Conception", sdf.parse("2013-02-16"), sdf.parse("2013-03-16"), 2000.0, proj1);
            Tache tache3 = new Tache("Développement", sdf.parse("2013-03-17"), sdf.parse("2013-05-17"), 3000.0, proj1);
            Tache tache4 = new Tache("Design", sdf.parse("2013-02-01"), sdf.parse("2013-03-01"), 1200.0, proj2);

            tacheDao.create(tache1);
            tacheDao.create(tache2);
            tacheDao.create(tache3);
            tacheDao.create(tache4);
            System.out.println("Tasks created successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Test 4: Create employee-task assignments
        System.out.println("\n=== Test 4: Creating Employee-Task Assignments ===");
        try {
            Employe emp1_loaded = employeDao.findById(1);
            Employe emp2_loaded = employeDao.findById(2);
            Employe emp3_loaded = employeDao.findById(3);

            Tache tache1_loaded = tacheDao.findById(1);
            Tache tache2_loaded = tacheDao.findById(2);
            Tache tache3_loaded = tacheDao.findById(3);
            Tache tache4_loaded = tacheDao.findById(4);

            EmployeTache et1 = new EmployeTache(sdf.parse("2013-02-10"), sdf.parse("2013-02-20"), emp1_loaded, tache1_loaded);
            EmployeTache et2 = new EmployeTache(sdf.parse("2013-03-10"), sdf.parse("2013-03-15"), emp2_loaded, tache2_loaded);
            EmployeTache et3 = new EmployeTache(sdf.parse("2013-04-10"), sdf.parse("2013-04-25"), emp3_loaded, tache3_loaded);
            EmployeTache et4 = new EmployeTache(sdf.parse("2013-02-01"), sdf.parse("2013-02-28"), emp2_loaded, tache4_loaded);

            employeTacheDao.create(et1);
            employeTacheDao.create(et2);
            employeTacheDao.create(et3);
            employeTacheDao.create(et4);
            System.out.println("Employee-task assignments created successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Test 5: Display all data
        System.out.println("\n=== Test 5: All Data ===");
        System.out.println("Employees:");
        List<Employe> allEmployees = employeDao.findAll();
        for (Employe e : allEmployees) {
            System.out.println("- " + e.getPrenom() + " " + e.getNom() + " (" + e.getTelephone() + ")");
        }

        System.out.println("\nProjects:");
        List<Projet> allProjects = projetDao.findAll();
        for (Projet p : allProjects) {
            System.out.println("- " + p.getNom() + " (Manager: " + p.getChefProjet().getPrenom() + " " + p.getChefProjet().getNom() + ")");
        }

        System.out.println("\nTasks:");
        List<Tache> allTasks = tacheDao.findAll();
        for (Tache t : allTasks) {
            System.out.println("- " + t.getNom() + " (" + t.getPrix() + " DH) - Project: " + t.getProjet().getNom());
        }

        System.out.println("\n=== All tests completed successfully! ===");
    }
}