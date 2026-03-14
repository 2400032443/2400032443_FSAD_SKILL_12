package com.inventory.main;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.query.Query;

import com.inventory.entity.Product;
import com.inventory.util.HibernateUtil;

public class HQLQueries {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        // 1. Sort by price ascending
        Query<Product> q1 = session.createQuery("FROM Product ORDER BY price ASC", Product.class);
        List<Product> list1 = q1.list();
        System.out.println("Products sorted by price (Ascending):");
        for(Product p : list1) {
            System.out.println(p.getName()+" - "+p.getPrice());
        }

        // 2. Sort by price descending
        Query<Product> q2 = session.createQuery("FROM Product ORDER BY price DESC", Product.class);
        List<Product> list2 = q2.list();
        System.out.println("\nProducts sorted by price (Descending):");
        for(Product p : list2) {
            System.out.println(p.getName()+" - "+p.getPrice());
        }

        // 3. Sort by quantity highest first
        Query<Product> q3 = session.createQuery("FROM Product ORDER BY quantity DESC", Product.class);
        List<Product> list3 = q3.list();
        System.out.println("\nProducts sorted by quantity (Highest first):");
        for(Product p : list3) {
            System.out.println(p.getName()+" - "+p.getQuantity());
        }

        // 4. Pagination – first 3 products
        Query<Product> q4 = session.createQuery("FROM Product", Product.class);
        q4.setFirstResult(0);
        q4.setMaxResults(3);

        System.out.println("\nFirst 3 products:");
        for(Product p : q4.list()) {
            System.out.println(p.getName());
        }

        // 5. Pagination – next 3 products
        Query<Product> q5 = session.createQuery("FROM Product", Product.class);
        q5.setFirstResult(3);
        q5.setMaxResults(3);

        System.out.println("\nNext 3 products:");
        for(Product p : q5.list()) {
            System.out.println(p.getName());
        }

        // 6a. Count total products
        Query<Long> q6 = session.createQuery("SELECT COUNT(*) FROM Product", Long.class);
        System.out.println("\nTotal Products: " + q6.uniqueResult());

        // 6b. Count products where quantity > 0
        Query<Long> q7 = session.createQuery("SELECT COUNT(*) FROM Product WHERE quantity > 0", Long.class);
        System.out.println("Products with quantity > 0: " + q7.uniqueResult());

        // 6c. Count products grouped by description
        Query<Object[]> q8 = session.createQuery(
                "SELECT description, COUNT(*) FROM Product GROUP BY description", Object[].class);

        System.out.println("\nProducts grouped by description:");
        for(Object[] row : q8.list()) {
            System.out.println(row[0] + " : " + row[1]);
        }

        // 6d. Minimum and Maximum price
        Query<Object[]> q9 = session.createQuery(
                "SELECT MIN(price), MAX(price) FROM Product", Object[].class);

        Object[] result = q9.uniqueResult();
        System.out.println("\nMinimum Price: " + result[0]);
        System.out.println("Maximum Price: " + result[1]);

        // 7. Filter products within price range
        Query<Product> q10 = session.createQuery(
                "FROM Product WHERE price BETWEEN 1000 AND 50000", Product.class);

        System.out.println("\nProducts within price range:");
        for(Product p : q10.list()) {
            System.out.println(p.getName()+" - "+p.getPrice());
        }

        // 8. LIKE queries

        // names starting with 'M'
        Query<Product> q11 = session.createQuery(
                "FROM Product WHERE name LIKE 'M%'", Product.class);

        System.out.println("\nProducts starting with M:");
        for(Product p : q11.list()) {
            System.out.println(p.getName());
        }

        // names ending with 'r'
        Query<Product> q12 = session.createQuery(
                "FROM Product WHERE name LIKE '%r'", Product.class);

        System.out.println("\nProducts ending with r:");
        for(Product p : q12.list()) {
            System.out.println(p.getName());
        }

        // names containing 'on'
        Query<Product> q13 = session.createQuery(
                "FROM Product WHERE name LIKE '%on%'", Product.class);

        System.out.println("\nProducts containing 'on':");
        for(Product p : q13.list()) {
            System.out.println(p.getName());
        }

        // names with exact length 5
        Query<Product> q14 = session.createQuery(
                "FROM Product WHERE LENGTH(name)=5", Product.class);

        System.out.println("\nProducts with name length 5:");
        for(Product p : q14.list()) {
            System.out.println(p.getName());
        }

        session.close();
    }
}