package com.ecommerce;
import java.sql.*;import java.util.*;
public class DatabaseDAO {
 private static final String DEFAULT_URL="jdbc:mysql://localhost:3306/ecommerce?useSSL=false&serverTimezone=UTC";
 private final String url=env("ECOM_DB_URL",DEFAULT_URL),user=env("ECOM_DB_USER","root"),password=System.getenv().getOrDefault("ECOM_DB_PASSWORD","");
 private static String env(String k,String d){String v=System.getenv(k);return v==null||v.isBlank()?d:v;}
 public Connection connect()throws SQLException{if(password.isBlank())throw new SQLException("ECOM_DB_PASSWORD is not set. Configure your MySQL password as an environment variable.");return DriverManager.getConnection(url,user,password);}
 public boolean testConnection()throws SQLException{try(Connection c=connect()){return c.isValid(5);}}
 public List<Product> getAllProducts()throws SQLException{List<Product> out=new ArrayList<>();String sql="SELECT product_id,product_name,price,category,stock_quantity,rating FROM products ORDER BY product_id";try(Connection c=connect();PreparedStatement ps=c.prepareStatement(sql);ResultSet rs=ps.executeQuery()){while(rs.next())out.add(new Product(rs.getInt("product_id"),rs.getString("product_name"),rs.getDouble("price"),rs.getString("category"),rs.getInt("stock_quantity"),rs.getDouble("rating")));}return out;}
 public void addProduct(Product p)throws SQLException{String sql="INSERT INTO products(product_id,product_name,price,category,stock_quantity,rating) VALUES(?,?,?,?,?,?)";try(Connection c=connect();PreparedStatement ps=c.prepareStatement(sql)){ps.setInt(1,p.getProductId());ps.setString(2,p.getProductName());ps.setDouble(3,p.getPrice());ps.setString(4,p.getCategory());ps.setInt(5,p.getStockQuantity());ps.setDouble(6,p.getRating());ps.executeUpdate();}}
 public void placeOrder(int orderId,int buyerId,int productId,int qty,String payment,String address)throws SQLException{
 if(qty<=0)throw new IllegalArgumentException("Quantity must be positive");
 String lock="SELECT price,stock_quantity FROM products WHERE product_id=? FOR UPDATE",stock="UPDATE products SET stock_quantity=stock_quantity-? WHERE product_id=? AND stock_quantity>=?",order="INSERT INTO orders(order_id,buyer_id,total_amount,status,payment_method,shipping_address) VALUES(?,?,?,'Pending',?,?)",item="INSERT INTO order_items(order_id,product_id,quantity,unit_price) VALUES(?,?,?,?)";
 try(Connection c=connect()){c.setAutoCommit(false);try{double price;int available;try(PreparedStatement ps=c.prepareStatement(lock)){ps.setInt(1,productId);try(ResultSet rs=ps.executeQuery()){if(!rs.next())throw new SQLException("Product not found: "+productId);price=rs.getDouble("price");available=rs.getInt("stock_quantity");}}
 if(available<qty)throw new SQLException("Insufficient stock. Available: "+available);
 try(PreparedStatement ps=c.prepareStatement(stock)){ps.setInt(1,qty);ps.setInt(2,productId);ps.setInt(3,qty);if(ps.executeUpdate()!=1)throw new SQLException("Unable to reserve product stock");}
 try(PreparedStatement ps=c.prepareStatement(order)){ps.setInt(1,orderId);ps.setInt(2,buyerId);ps.setDouble(3,price*qty);ps.setString(4,payment);ps.setString(5,address);ps.executeUpdate();}
 try(PreparedStatement ps=c.prepareStatement(item)){ps.setInt(1,orderId);ps.setInt(2,productId);ps.setInt(3,qty);ps.setDouble(4,price);ps.executeUpdate();}c.commit();
 }catch(SQLException|RuntimeException ex){c.rollback();throw ex;}finally{c.setAutoCommit(true);}}
 }
}