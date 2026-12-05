package com.ecommerce;
public class User {
 protected final int userId; protected final String name,email,mobileNo,address;
 public User(int userId,String name,String email,String mobileNo,String address){this.userId=userId;this.name=requireText(name,"name");this.email=requireText(email,"email");this.mobileNo=requireText(mobileNo,"mobile number");this.address=requireText(address,"address");}
 protected static String requireText(String v,String f){if(v==null||v.isBlank())throw new IllegalArgumentException(f+" cannot be empty");return v.trim();}
 public int getUserId(){return userId;} public String getName(){return name;} public String getEmail(){return email;}
 public void displayInfo(){System.out.println("User ID: "+userId+"\nUser: "+name+"\nEmail: "+email+"\nMobile: "+mobileNo+"\nAddress: "+address);}
}