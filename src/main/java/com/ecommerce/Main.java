package com.ecommerce;
public class Main {
 public static void main(String[] args){
 Buyer buyer=new Buyer(1,"Prateek","prateek@example.com","0000000000","Faridabad","Faridabad","UPI");
 Seller seller=new Seller(2,"Amit","amit@example.com","0000000000","Faridabad","TechStore","","Delhi");
 Product laptop=new Product(101,"Laptop",55000.0,"Electronics",10,4.5);
 System.out.println("===== ONLINE E-COMMERCE PLATFORM =====");buyer.displayInfo();
 System.out.println("\n===== SELLER =====");seller.displayInfo();seller.addProduct(laptop);
 System.out.println("\n===== PRODUCT =====");laptop.displayProduct();
 System.out.println("\n===== SAMPLE ORDER =====");buyer.placeOrder(laptop,2);new Order(1001,buyer,laptop,2,"Pending").displayOrder();
 ProductCatalog<Product> catalog=new ProductCatalog<>();catalog.add(laptop);System.out.println("\nProducts in generic catalogue: "+catalog.getAll().size());
 System.out.println("\n===== MYSQL JDBC CHECK =====");
 try{DatabaseDAO dao=new DatabaseDAO();if(dao.testConnection()){System.out.println("Database connected successfully.");for(Product p:dao.getAllProducts())p.displayProduct();}else System.out.println("Database connection could not be validated.");}
 catch(Exception e){System.out.println("Database is not connected: "+e.getMessage());System.out.println("Follow README.md to create the database and set ECOM_DB_URL, ECOM_DB_USER and ECOM_DB_PASSWORD.");}
 }
}