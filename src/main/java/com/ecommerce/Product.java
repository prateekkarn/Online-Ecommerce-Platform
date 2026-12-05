package com.ecommerce;
public class Product {
 private final int productId;private final String productName,category;private final double price,rating;private int stockQuantity;
 public Product(int id,String name,double price,String category,int stock,double rating){if(id<=0)throw new IllegalArgumentException("Product ID must be positive");if(price<0||stock<0||rating<0||rating>5)throw new IllegalArgumentException("Invalid product values");productId=id;productName=User.requireText(name,"product name");this.price=price;this.category=User.requireText(category,"category");stockQuantity=stock;this.rating=rating;}
 public int getProductId(){return productId;}public String getProductName(){return productName;}public double getPrice(){return price;}public String getCategory(){return category;}public synchronized int getStockQuantity(){return stockQuantity;}public double getRating(){return rating;}
 public synchronized boolean reserveStock(int q){if(q<=0)throw new IllegalArgumentException("Quantity must be positive");if(stockQuantity<q)return false;stockQuantity-=q;return true;}
 public synchronized void restock(int q){if(q<=0)throw new IllegalArgumentException("Quantity must be positive");stockQuantity+=q;}
 public void displayProduct(){System.out.printf("Product ID: %d%nProduct Name: %s%nPrice: ₹%.2f%nCategory: %s%nStock: %d%nRating: %.1f%n",productId,productName,price,category,getStockQuantity(),rating);}
}