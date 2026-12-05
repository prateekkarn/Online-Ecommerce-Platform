package com.ecommerce;
public class Order {
 private final int orderId,quantity;private final Buyer buyer;private final Product product;private final double totalAmount;private String status;
 public Order(int id,Buyer buyer,Product product,int qty,String status){if(id<=0||qty<=0)throw new IllegalArgumentException("Order ID and quantity must be positive");if(buyer==null||product==null)throw new IllegalArgumentException("Buyer and product are required");orderId=id;this.buyer=buyer;this.product=product;quantity=qty;totalAmount=product.getPrice()*qty;this.status=User.requireText(status,"order status");}
 public int getOrderId(){return orderId;}public Buyer getBuyer(){return buyer;}public Product getProduct(){return product;}public int getQuantity(){return quantity;}public double getTotalAmount(){return totalAmount;}
 public synchronized String getStatus(){return status;}public synchronized void setStatus(String s){status=User.requireText(s,"order status");}
 public void displayOrder(){System.out.printf("Order ID: %d%nBuyer: %s%nProduct: %s%nQuantity: %d%nTotal: ₹%.2f%nStatus: %s%n",orderId,buyer.getName(),product.getProductName(),quantity,totalAmount,getStatus());}
}