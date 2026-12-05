package com.ecommerce;
public class Seller extends User {
 private final String shopName,gstNo,businessAddress;
 public Seller(int id,String name,String email,String mobile,String address,String shop,String gst,String business){super(id,name,email,mobile,address);shopName=requireText(shop,"shop name");gstNo=gst==null?"":gst.trim();businessAddress=requireText(business,"business address");}
 public void addProduct(Product p){if(p==null)throw new IllegalArgumentException("Product is required");System.out.println(name+" added product: "+p.getProductName()+" | Category: "+p.getCategory());}
 public String getShopName(){return shopName;} public String getGstNo(){return gstNo;} public String getBusinessAddress(){return businessAddress;}
}