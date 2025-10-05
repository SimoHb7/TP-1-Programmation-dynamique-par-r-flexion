package presentation;

import dao.IDao;
import metier.IMetier;

import java.io.File;
import java.lang.reflect.Method;
import java.util.Scanner;

/**
 * Classe principale qui utilise la Réflexion pour l'Injection de Dépendances.
 */
public class Presentation2 {
    public static void main(String[] args) throws Exception {
        
        System.out.println("--- Démarrage de l'application (Injection par Réflexion) ---");
        
        // --- 1. Lecture du fichier de configuration ---
        Scanner scanner = new Scanner(new File("config.txt"));
        String daoClassName = scanner.nextLine();
        String metierClassName = scanner.nextLine();
        
        // --- 2. Instanciation de la classe DAO par Réflexion ---
        Class<?> cDao = Class.forName(daoClassName);
        IDao dao = (IDao) cDao.getDeclaredConstructor().newInstance();
        
        // --- 3. Instanciation de la classe Métier par Réflexion ---
        Class<?> cMetier = Class.forName(metierClassName);
        IMetier metier = (IMetier) cMetier.getDeclaredConstructor().newInstance();
        
        // --- 4. Injection de la dépendance (Appel de setDao via Réflexion) ---
        Method setDaoMethod = cMetier.getMethod("setDao", IDao.class);
        setDaoMethod.invoke(metier, dao);
        
        // --- 5. Exécution et fermeture ---
        double resultat = metier.calcul();
        System.out.println("\n--- Résultat du calcul ---\nRésultats = " + resultat);
        
        scanner.close(); // Fermeture du Scanner
    }
}
