import ma.projet.dao.IDao;
import ma.projet.beans.*;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class TestEtatCivil {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(HibernateUtil.class);

        // Get service beans using teacher's pattern (avoiding proxy casting)
        @SuppressWarnings("unchecked")
        IDao<Homme> hommeDao = (IDao<Homme>) context.getBean("hommeService");

        @SuppressWarnings("unchecked")
        IDao<Femme> femmeDao = (IDao<Femme>) context.getBean("femmeService");

        @SuppressWarnings("unchecked")
        IDao<Mariage> mariageDao = (IDao<Mariage>) context.getBean("mariageService");

        // Get SessionFactory for custom methods (avoiding proxy issues)
        SessionFactory sessionFactory = context.getBean(SessionFactory.class);

        // Clear existing data first
        System.out.println("=== Clearing existing data ===");
        Session clearSession = sessionFactory.openSession();
        try {
            clearSession.beginTransaction();
            clearSession.createQuery("delete from Mariage").executeUpdate();
            clearSession.createQuery("delete from Homme").executeUpdate();
            clearSession.createQuery("delete from Femme").executeUpdate();
            clearSession.getTransaction().commit();
            System.out.println("Existing data cleared successfully!");
        } catch (Exception e) {
            clearSession.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            clearSession.close();
        }

        // Test 1: Create 10 women
        System.out.println("\n=== Test 1: Creating 10 Women ===");
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        try {
            Femme f1 = new Femme("RAMI", "SALIMA", "0123456789", "Casablanca", sdf.parse("1970-05-15"));
            Femme f2 = new Femme("ALI", "AMAL", "0123456790", "Rabat", sdf.parse("1975-08-20"));
            Femme f3 = new Femme("ALAOUI", "WAFA", "0123456791", "Fès", sdf.parse("1980-03-10"));
            Femme f4 = new Femme("ALAMI", "KARIMA", "0123456792", "Marrakech", sdf.parse("1965-12-05"));
            Femme f5 = new Femme("BENALI", "FATIMA", "0123456793", "Tanger", sdf.parse("1972-07-18"));
            Femme f6 = new Femme("CHAOUI", "AICHA", "0123456794", "Agadir", sdf.parse("1978-09-25"));
            Femme f7 = new Femme("DAHBI", "ZINEB", "0123456795", "Meknès", sdf.parse("1982-04-12"));
            Femme f8 = new Femme("ELAMI", "KHADIJA", "0123456796", "Oujda", sdf.parse("1976-11-30"));
            Femme f9 = new Femme("FARID", "MARIAM", "0123456797", "Tétouan", sdf.parse("1985-06-08"));
            Femme f10 = new Femme("GHARBI", "NAIMA", "0123456798", "Kénitra", sdf.parse("1973-01-22"));

            femmeDao.create(f1); femmeDao.create(f2); femmeDao.create(f3); femmeDao.create(f4); femmeDao.create(f5);
            femmeDao.create(f6); femmeDao.create(f7); femmeDao.create(f8); femmeDao.create(f9); femmeDao.create(f10);
            System.out.println("10 women created successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Test 2: Create 5 men
        System.out.println("\n=== Test 2: Creating 5 Men ===");
        try {
            Homme h1 = new Homme("SAFI", "SAID", "0987654321", "Casablanca", sdf.parse("1960-03-15"));
            Homme h2 = new Homme("BENJELLOUN", "AHMED", "0987654322", "Rabat", sdf.parse("1965-07-20"));
            Homme h3 = new Homme("ALAOUI", "MOHAMED", "0987654323", "Fès", sdf.parse("1970-11-10"));
            Homme h4 = new Homme("CHAOUI", "HASSAN", "0987654324", "Marrakech", sdf.parse("1968-09-05"));
            Homme h5 = new Homme("DAHBI", "YOUSSEF", "0987654325", "Tanger", sdf.parse("1975-04-18"));

            hommeDao.create(h1); hommeDao.create(h2); hommeDao.create(h3); hommeDao.create(h4); hommeDao.create(h5);
            System.out.println("5 men created successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Test 3: Create marriages
        System.out.println("\n=== Test 3: Creating Marriages ===");
        try {
            // Get all men and women to find their actual IDs
            List<Homme> allMen = hommeDao.findAll();
            List<Femme> allWomen = femmeDao.findAll();

            if (allMen.size() >= 3 && allWomen.size() >= 8) {
                Homme h1 = allMen.get(0); // SAFI SAID
                Homme h2 = allMen.get(1); // BENJELLOUN AHMED
                Homme h3 = allMen.get(2); // ALAOUI MOHAMED

                Femme f1 = allWomen.get(0); // SALIMA RAMI
                Femme f2 = allWomen.get(1); // AMAL ALI
                Femme f3 = allWomen.get(2); // WAFA ALAOUI
                Femme f4 = allWomen.get(3); // KARIMA ALAMI
                Femme f5 = allWomen.get(4); // FATIMA BENALI
                Femme f6 = allWomen.get(5); // AICHA CHAOUI
                Femme f7 = allWomen.get(6); // ZINEB DAHBI
                Femme f8 = allWomen.get(7); // KHADIJA ELAMI

                // SAFI SAID marriages (4 marriages)
                Mariage m1 = new Mariage(sdf.parse("1989-09-03"), sdf.parse("1990-09-03"), 0, h1, f4); // Failed marriage
                Mariage m2 = new Mariage(sdf.parse("1990-09-03"), null, 4, h1, f1); // Current marriage
                Mariage m3 = new Mariage(sdf.parse("1995-09-03"), null, 2, h1, f2); // Current marriage
                Mariage m4 = new Mariage(sdf.parse("2000-11-04"), null, 3, h1, f3); // Current marriage

                // BENJELLOUN AHMED marriages (2 marriages)
                Mariage m5 = new Mariage(sdf.parse("1995-06-15"), null, 2, h2, f5); // Current marriage
                Mariage m6 = new Mariage(sdf.parse("2000-08-20"), null, 1, h2, f6); // Current marriage

                // ALAOUI MOHAMED marriages (2 marriages)
                Mariage m7 = new Mariage(sdf.parse("1998-12-10"), null, 3, h3, f7); // Current marriage
                Mariage m8 = new Mariage(sdf.parse("2005-03-15"), null, 1, h3, f8); // Current marriage

                mariageDao.create(m1); mariageDao.create(m2); mariageDao.create(m3); mariageDao.create(m4);
                mariageDao.create(m5); mariageDao.create(m6); mariageDao.create(m7); mariageDao.create(m8);
                System.out.println("Marriages created successfully!");
            } else {
                System.out.println("Not enough men or women created for marriages!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Test 4: Display all women
        System.out.println("\n=== Test 4: List of All Women ===");
        List<Femme> allWomen = femmeDao.findAll();
        for (Femme f : allWomen) {
            System.out.println("- " + f.getPrenom() + " " + f.getNom() + " (Born: " + f.getDateNaissance() + ")");
        }

        // Test 5: Display oldest woman
        System.out.println("\n=== Test 5: Oldest Woman ===");
        Session session = sessionFactory.openSession();
        try {
            session.beginTransaction();
            Femme oldestWoman = session.createQuery("from Femme f order by f.dateNaissance asc", Femme.class)
                    .setMaxResults(1)
                    .uniqueResult();
            if (oldestWoman != null) {
                System.out.println("Oldest woman: " + oldestWoman.getPrenom() + " " + oldestWoman.getNom() +
                        " (Born: " + oldestWoman.getDateNaissance() + ")");
            }
            session.getTransaction().commit();
        } catch (Exception e) {
            session.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }

        // Test 6: Display wives of a given man
        System.out.println("\n=== Test 6: Wives of SAFI SAID ===");
        session = sessionFactory.openSession();
        try {
            session.beginTransaction();
            // Find SAFI SAID by name instead of ID (get first one if duplicates)
            List<Homme> safiSaidList = session.createQuery("from Homme h where h.nom = 'SAFI' and h.prenom = 'SAID'", Homme.class)
                    .list();

            if (!safiSaidList.isEmpty()) {
                Homme safiSaid = safiSaidList.get(0); // Take first one
                List<Object[]> wives = session.createQuery("select f.nom, f.prenom, m.dateDebut, m.dateFin, m.nbrEnfant from Femme f join Mariage m on f.id = m.femme.id where m.homme.id = :hommeId and m.dateDebut between :dateDebut and :dateFin")
                        .setParameter("hommeId", safiSaid.getId())
                        .setParameter("dateDebut", sdf.parse("1980-01-01"))
                        .setParameter("dateFin", sdf.parse("2010-12-31"))
                        .list();
                System.out.println("Wives between 1980-2010:");
                for (Object[] wife : wives) {
                    System.out.println("- " + wife[1] + " " + wife[0] + " (Marriage: " + wife[2] + " to " + wife[3] + ", Children: " + wife[4] + ")");
                }
            } else {
                System.out.println("SAFI SAID not found!");
            }
            session.getTransaction().commit();
        } catch (Exception e) {
            session.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }

        // Test 7: Display number of children for a woman between dates
        System.out.println("\n=== Test 7: Number of Children for SALIMA RAMI ===");
        session = sessionFactory.openSession();
        try {
            session.beginTransaction();
            // Find SALIMA RAMI by name (get first one if duplicates)
            List<Femme> salimaRamiList = session.createQuery("from Femme f where f.nom = 'RAMI' and f.prenom = 'SALIMA'", Femme.class)
                    .list();

            if (!salimaRamiList.isEmpty()) {
                Femme salimaRami = salimaRamiList.get(0); // Take first one
                String nativeQuery = "SELECT SUM(m.nbr_enfant) FROM mariage m WHERE m.femme_id = :femmeId AND m.date_debut BETWEEN :dateDebut AND :dateFin";
                Object result = session.createNativeQuery(nativeQuery)
                        .setParameter("femmeId", salimaRami.getId())
                        .setParameter("dateDebut", sdf.parse("1990-01-01"))
                        .setParameter("dateFin", sdf.parse("2000-12-31"))
                        .uniqueResult();
                int childrenCount = result != null ? ((Number) result).intValue() : 0;
                System.out.println("Number of children for SALIMA RAMI between 1990-2000: " + childrenCount);
            } else {
                System.out.println("SALIMA RAMI not found!");
            }
            session.getTransaction().commit();
        } catch (Exception e) {
            session.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }

        // Test 8: Display women married at least twice
        System.out.println("\n=== Test 8: Women Married at Least Twice ===");
        session = sessionFactory.openSession();
        try {
            session.beginTransaction();
            List<Femme> womenMarriedTwice = session.createQuery("select f from Femme f where (select count(m) from Mariage m where m.femme.id = f.id) >= 2", Femme.class).list();
            System.out.println("Women married at least twice:");
            for (Femme f : womenMarriedTwice) {
                System.out.println("- " + f.getPrenom() + " " + f.getNom());
            }
            session.getTransaction().commit();
        } catch (Exception e) {
            session.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }

        // Test 9: Display men married to 4 women between dates
        System.out.println("\n=== Test 9: Men Married to 4+ Women Between 1980-2010 ===");
        session = sessionFactory.openSession();
        try {
            session.beginTransaction();
            String hql = "select count(distinct h) from Homme h where h.id in " +
                    "(select m.homme.id from Mariage m where m.dateDebut between :dateDebut and :dateFin " +
                    "group by m.homme.id having count(m) >= 4)";
            Long result = (Long) session.createQuery(hql)
                    .setParameter("dateDebut", sdf.parse("1980-01-01"))
                    .setParameter("dateFin", sdf.parse("2010-12-31"))
                    .uniqueResult();
            int menWith4Wives = result != null ? result.intValue() : 0;
            System.out.println("Number of men married to 4+ women between 1980-2010: " + menWith4Wives);
            session.getTransaction().commit();
        } catch (Exception e) {
            session.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }

        // Test 10: Display marriages of a man with all details (formatted as requested)
        System.out.println("\n=== Test 10: Marriages of SAFI SAID with Details ===");
        session = sessionFactory.openSession();
        try {
            session.beginTransaction();
            // Find SAFI SAID by name (get first one if duplicates)
            List<Homme> hommeList = session.createQuery("from Homme h where h.nom = 'SAFI' and h.prenom = 'SAID'", Homme.class)
                    .list();

            if (!hommeList.isEmpty()) {
                Homme homme = hommeList.get(0); // Take first one
                System.out.println("Nom : " + homme.getNom() + " " + homme.getPrenom());

                List<Object[]> marriages = session.createQuery("select f.nom, f.prenom, m.dateDebut, m.dateFin, m.nbrEnfant from Femme f join Mariage m on f.id = m.femme.id where m.homme.id = :hommeId order by m.dateDebut")
                        .setParameter("hommeId", homme.getId())
                        .list();

                System.out.println("Mariages En Cours :");
                int currentMarriageCount = 1;
                int failedMarriageCount = 1;
                boolean failedMarriagesPrinted = false;

                for (Object[] marriage : marriages) {
                    if (marriage[3] == null) { // dateFin is null = current marriage
                        System.out.println(currentMarriageCount + ". Femme : " + marriage[1] + " " + marriage[0] +
                                "   Date Début : " + marriage[2] + "    Nbr Enfants : " + marriage[4]);
                        currentMarriageCount++;
                    } else { // dateFin is not null = failed marriage
                        if (!failedMarriagesPrinted) {
                            System.out.println("Mariages échoués :");
                            failedMarriagesPrinted = true;
                        }
                        System.out.println(failedMarriageCount + ". Femme : " + marriage[1] + " " + marriage[0] +
                                "  Date Début : " + marriage[2] + "    Date Fin : " + marriage[3] + "    Nbr Enfants : " + marriage[4]);
                        failedMarriageCount++;
                    }
                }
            } else {
                System.out.println("SAFI SAID not found!");
            }
            session.getTransaction().commit();
        } catch (Exception e) {
            session.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }

        System.out.println("\n=== All tests completed successfully! ===");
    }
}