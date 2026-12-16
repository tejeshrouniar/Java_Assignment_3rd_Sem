/*
 * Question 7:
 * Implement a simple inventory management system using:
 * (1) ArrayList to store and sort products by price using Comparator;
 * (2) HashMap to store product ID-name pairs with lookup, update, delete;
 * (3) HashSet to remove duplicate entries;
 * (4) PriorityQueue to process orders by priority.
 * Demonstrate Iterator and enhanced for-loop across all collections.
 */

import java.util.*;

// Product class for inventory
class Product {
    int id;
    String name;
    double price;

    public Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    @Override
    public String toString() {
        return "Product[id=" + id + ", name=" + name + ", price=" + price + "]";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Product product = (Product) o;
        return id == product.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

// Order class with priority for PriorityQueue
class Order implements Comparable<Order> {
    int orderId;
    String item;
    int priority; // lower number = higher priority

    public Order(int orderId, String item, int priority) {
        this.orderId = orderId;
        this.item = item;
        this.priority = priority;
    }

    @Override
    public int compareTo(Order other) {
        return Integer.compare(this.priority, other.priority);
    }

    @Override
    public String toString() {
        return "Order[id=" + orderId + ", item=" + item + ", priority=" + priority + "]";
    }
}

public class Q07_InventoryManagement {

    public static void main(String[] args) {
        System.out.println("=== Inventory Management System ===\n");

        // ---------------------------------------------------------
        // (1) ArrayList + Comparator: store and sort products by price
        // ---------------------------------------------------------
        System.out.println("--- (1) ArrayList: Products sorted by price ---");
        List<Product> productList = new ArrayList<>();
        productList.add(new Product(101, "Laptop", 55000.0));
        productList.add(new Product(102, "Mouse", 750.0));
        productList.add(new Product(103, "Keyboard", 1200.0));
        productList.add(new Product(104, "Monitor", 15000.0));
        productList.add(new Product(105, "Headphones", 3000.0));

        // Enhanced for-loop before sorting
        System.out.println("Original order (enhanced for-loop):");
        for (Product p : productList) {
            System.out.println(p);
        }

        // Sort by price using Comparator (lambda)
        productList.sort(Comparator.comparingDouble(p -> p.price));

        System.out.println("\nSorted by price (ascending):");
        for (Product p : productList) {
            System.out.println(p);
        }

        // Demonstrate Iterator on ArrayList
        System.out.println("\nUsing Iterator:");
        Iterator<Product> it = productList.iterator();
        while (it.hasNext()) {
            Product p = it.next();
            System.out.println("Iterator -> " + p.name + " : " + p.price);
        }
        System.out.println();

        // ---------------------------------------------------------
        // (2) HashMap: product ID -> name pairs with lookup/update/delete
        // ---------------------------------------------------------
        System.out.println("--- (2) HashMap: Product ID -> Name ---");
        Map<Integer, String> productMap = new HashMap<>();
        productMap.put(101, "Laptop");
        productMap.put(102, "Mouse");
        productMap.put(103, "Keyboard");

        // Lookup
        System.out.println("Lookup ID 102: " + productMap.get(102));

        // Update
        productMap.put(102, "Wireless Mouse");
        System.out.println("After update ID 102: " + productMap.get(102));

        // Delete
        productMap.remove(103);
        System.out.println("After removing ID 103, map contains 103? " + productMap.containsKey(103));

        // Enhanced for-loop over map entries
        System.out.println("All products in map:");
        for (Map.Entry<Integer, String> entry : productMap.entrySet()) {
            System.out.println("ID " + entry.getKey() + " = " + entry.getValue());
        }
        System.out.println();

        // ---------------------------------------------------------
        // (3) HashSet: remove duplicate entries
        // ---------------------------------------------------------
        System.out.println("--- (3) HashSet: Remove duplicate products ---");
        Set<Product> productSet = new HashSet<>();
        productSet.add(new Product(101, "Laptop", 55000.0));
        productSet.add(new Product(102, "Mouse", 750.0));
        productSet.add(new Product(101, "Laptop", 55000.0)); // duplicate (same id)
        productSet.add(new Product(103, "Keyboard", 1200.0));

        System.out.println("Unique products in HashSet (size = " + productSet.size() + "):");
        for (Product p : productSet) {
            System.out.println(p);
        }
        System.out.println();

        // ---------------------------------------------------------
        // (4) PriorityQueue: process orders by priority
        // ---------------------------------------------------------
        System.out.println("--- (4) PriorityQueue: Orders by priority ---");
        PriorityQueue<Order> orderQueue = new PriorityQueue<>();
        orderQueue.add(new Order(1, "Laptop", 3));
        orderQueue.add(new Order(2, "Mouse", 1)); // highest priority
        orderQueue.add(new Order(3, "Keyboard", 2));
        orderQueue.add(new Order(4, "Monitor", 3));

        System.out.println("Processing orders (lowest priority number first):");
        while (!orderQueue.isEmpty()) {
            Order order = orderQueue.poll(); // removes head (highest priority)
            System.out.println("Processing " + order);
        }
        System.out.println();

        System.out.println("=== All collection operations demonstrated ===");
    }
}
