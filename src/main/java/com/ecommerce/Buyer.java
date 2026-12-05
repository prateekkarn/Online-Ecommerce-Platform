package com.ecommerce;
public class Buyer extends User {
 private final String shippingAddress,paymentMethod;
 public Buyer(int id,String name,String email,String mobile,String address,String shipping,String payment){super(id,name,email,mobile,address);shippingAddress=requireText(shipping,"shipping address");paymentMethod=requireText(payment,"payment method");}
 public String getShippingAddress(){return shippingAddress;} public String getPaymentMethod(){return paymentMethod;}
 public void placeOrder(Product p,int qty){if(p==null)throw new IllegalArgumentException("Product is required");if(qty<=0)throw new IllegalArgumentException("Quantity must be greater than zero");System.out.printf("Buyer: %s%nProduct: %s%nQuantity: %d%nTotal: ₹%.2f%nPayment Method: %s%nShipping Address: %s%n",name,p.getProductName(),qty,p.getPrice()*qty,paymentMethod,shippingAddress);}
}