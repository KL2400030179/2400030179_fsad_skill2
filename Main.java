package com.example;

import javax.persistence.EntityManager;

public class Main {

    public static void main(String[] args) {
        EntityManager em = null;

        try {
            em = HibernateUtil.getEntityManager();

            // 1. Create (Insert) multiple Product records
            System.out.println("=== Creating Products ===");
            em.getTransaction().begin();

            Product laptop = new Product("Gaming Laptop", "High-performance gaming laptop with RTX graphics", 1299.99, 10);
            em.persist(laptop);

            Product mouse = new Product("Wireless Mouse", "Ergonomic wireless mouse with long battery life", 49.99, 50);
            em.persist(mouse);

            Product keyboard = new Product("Mechanical Keyboard", "RGB backlit mechanical keyboard", 89.99, 25);
            em.persist(keyboard);

            Product monitor = new Product("4K Monitor", "27-inch 4K UHD monitor", 399.99, 15);
            em.persist(monitor);

            em.getTransaction().commit();

            System.out.println("Products created successfully!");
            System.out.println("Laptop ID: " + laptop.getId());
            System.out.println("Mouse ID: " + mouse.getId());
            System.out.println("Keyboard ID: " + keyboard.getId());
            System.out.println("Monitor ID: " + monitor.getId());

            // 2. Read (Retrieve) a product using its id
            System.out.println("\n=== Retrieving Product ===");
            Product retrievedProduct = em.find(Product.class, laptop.getId());
            if (retrievedProduct != null) {
                System.out.println("Retrieved product: " + retrievedProduct);
            } else {
                System.out.println("Product not found!");
            }

            // 3. Update the price and quantity of a selected product
            System.out.println("\n=== Updating Product ===");
            em.getTransaction().begin();
            retrievedProduct.setPrice(1199.99);
            retrievedProduct.setQuantity(8);
            em.getTransaction().commit();
            System.out.println("Product updated: " + retrievedProduct);

            // 4. Delete a product record by id (simulating discontinued product)
            System.out.println("\n=== Deleting Product ===");
            em.getTransaction().begin();
            Product productToDelete = em.find(Product.class, mouse.getId());
            if (productToDelete != null) {
                em.remove(productToDelete);
                System.out.println("Product deleted: " + productToDelete.getName());
            } else {
                System.out.println("Product to delete not found!");
            }
            em.getTransaction().commit();

            // Verify deletion
            Product verifyDelete = em.find(Product.class, mouse.getId());
            if (verifyDelete == null) {
                System.out.println("Verification: Product successfully deleted.");
            }

        } catch (Exception e) {
            System.err.println("Error during CRUD operations: " + e.getMessage());
            e.printStackTrace();
            if (em != null && em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
        } finally {
            if (em != null) {
                em.close();
            }
            HibernateUtil.close();
        }
    }
}