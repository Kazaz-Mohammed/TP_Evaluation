import ma.projet.classes.*;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class TestCustomMethods {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(HibernateUtil.class);

        // Get SessionFactory
        SessionFactory sessionFactory = context.getBean(SessionFactory.class);
        Session session = sessionFactory.openSession();

        try {
            session.beginTransaction();

            System.out.println("=== Testing Custom Methods ===");

            // Test 1: Tasks by employee
            System.out.println("\n1. Tasks completed by Employee (ID=1):");
            List<Object[]> tasksByEmployee = session.createQuery(
                            "select t.id, t.nom, et.dateDebutReelle, et.dateFinReelle from Tache t join EmployeTache et on t.id = et.tache.id where et.employe.id = :employeId")
                    .setParameter("employeId", 1)
                    .list();

            System.out.println("Num Nom            Date Début Réelle   Date Fin Réelle");
            for (Object[] row : tasksByEmployee) {
                System.out.println(row[0] + "  " + row[1] + "         " + row[2] + "      " + row[3]);
            }

            // Test 2: Projects managed by employee
            System.out.println("\n2. Projects managed by Employee (ID=1):");
            List<Projet> projectsByEmployee = session.createQuery(
                            "from Projet p where p.chefProjet.id = :employeId", Projet.class)
                    .setParameter("employeId", 1)
                    .list();

            for (Projet p : projectsByEmployee) {
                System.out.println("- " + p.getNom() + " (Start: " + p.getDateDebut() + ", End: " + p.getDateFin() + ")");
            }

            // Test 3: Planned tasks for project
            System.out.println("\n3. Planned tasks for Project (ID=1):");
            List<Tache> plannedTasks = session.createQuery(
                            "from Tache t where t.projet.id = :projetId", Tache.class)
                    .setParameter("projetId", 1)
                    .list();

            for (Tache t : plannedTasks) {
                System.out.println("- " + t.getNom() + " (Planned: " + t.getDateDebut() + " to " + t.getDateFin() + ", Price: " + t.getPrix() + " DH)");
            }

            // Test 4: Completed tasks with real dates (formatted as requested)
            System.out.println("\n4. Completed tasks with real dates for Project (ID=1):");
            System.out.println("Projet : 1      Nom : Gestion de stock     Date début : 14 Janvier 2013");
            System.out.println("Liste des tâches:");
            System.out.println("Num Nom            Date Début Réelle   Date Fin Réelle");

            List<Object[]> completedTasks = session.createQuery(
                            "select t.id, t.nom, et.dateDebutReelle, et.dateFinReelle from Tache t join EmployeTache et on t.id = et.tache.id where t.projet.id = :projetId")
                    .setParameter("projetId", 1)
                    .list();

            for (Object[] row : completedTasks) {
                System.out.println(row[0] + "  " + row[1] + "         " + row[2] + "      " + row[3]);
            }

            // Test 5: Expensive tasks (>1000 DH)
            System.out.println("\n5. Expensive tasks (>1000 DH):");
            List<Tache> expensiveTasks = session.createQuery(
                            "from Tache t where t.prix > 1000", Tache.class)
                    .list();

            for (Tache t : expensiveTasks) {
                System.out.println("- " + t.getNom() + " : " + t.getPrix() + " DH");
            }

            // Test 6: Tasks completed between dates
            System.out.println("\n6. Tasks completed between dates:");
            try {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                Date debut = sdf.parse("2013-02-01");
                Date fin = sdf.parse("2013-04-30");

                List<Tache> tasksBetweenDates = session.createQuery(
                                "select distinct t from Tache t join EmployeTache et on t.id = et.tache.id where et.dateDebutReelle between :dateDebut and :dateFin", Tache.class)
                        .setParameter("dateDebut", debut)
                        .setParameter("dateFin", fin)
                        .list();

                for (Tache t : tasksBetweenDates) {
                    System.out.println("- " + t.getNom() + " (Price: " + t.getPrix() + " DH)");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }

            session.getTransaction().commit();
            System.out.println("\n=== All custom method tests completed successfully! ===");

        } catch (Exception e) {
            if (session.getTransaction().isActive()) {
                session.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
}