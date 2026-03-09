import dao.IDao;
import entities.Category;
import entities.Product;
import metier.CategoryDaoImpl;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import util.HibernateConfig;

import java.util.List;

public class TestCategoryProduct {
    public static void main(String[] args) {
        ApplicationContext context =
                new AnnotationConfigApplicationContext(HibernateConfig.class);

        IDao<Category> categoryDao = context.getBean("categoryDaoImpl", IDao.class);
        IDao<Product> productDao = context.getBean("productDaoImpl", IDao.class);

        try {
            // 1. Créer des catégories
            System.out.println("=== Création des catégories ===");
            Category electronics = new Category("Électronique", "Produits électroniques");
            Category books = new Category("Livres", "Tous types de livres");

            categoryDao.create(electronics);
            categoryDao.create(books);

            System.out.println("Catégories créées :");
            System.out.println("  " + electronics);
            System.out.println("  " + books);

            // 2. Créer des produits avec catégories
            System.out.println("\n=== Création des produits avec catégories ===");

            Product laptop = new Product("Ordinateur Portable", 899.99, electronics);
            Product smartphone = new Product("Smartphone", 599.99, electronics);
            Product book1 = new Product("Java Programming", 45.99, books);
            Product book2 = new Product("Spring in Action", 55.99, books);

            productDao.create(laptop);
            productDao.create(smartphone);
            productDao.create(book1);
            productDao.create(book2);

            System.out.println("Produits créés :");
            System.out.println("  " + laptop);
            System.out.println("  " + smartphone);
            System.out.println("  " + book1);
            System.out.println("  " + book2);

            // 3. Afficher tous les produits avec leurs catégories
            System.out.println("\n=== Tous les produits ===");
            List<Product> allProducts = productDao.findAll();
            for (Product p : allProducts) {
                System.out.println("  " + p);
            }

            // 4. Afficher les produits par catégorie
            System.out.println("\n=== Produits par catégorie ===");
            CategoryDaoImpl categoryDaoImpl = (CategoryDaoImpl) categoryDao;

            System.out.println("\nProduits Électronique :");
            List<Product> electronicsProducts = categoryDaoImpl.getProductsByCategory(electronics.getId());
            for (Product p : electronicsProducts) {
                System.out.println("  - " + p.getName() + " : " + p.getPrice() + "€");
            }

            System.out.println("\nProduits Livres :");
            List<Product> booksProducts = categoryDaoImpl.getProductsByCategory(books.getId());
            for (Product p : booksProducts) {
                System.out.println("  - " + p.getName() + " : " + p.getPrice() + "€");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ((AnnotationConfigApplicationContext) context).close();
        }
    }
}