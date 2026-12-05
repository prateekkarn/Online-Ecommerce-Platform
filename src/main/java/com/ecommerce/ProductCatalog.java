package com.ecommerce;
import java.util.*;
public class ProductCatalog<T extends Product> {
 private final Map<Integer,T> products=new HashMap<>();
 public synchronized void add(T p){Objects.requireNonNull(p,"product");if(products.putIfAbsent(p.getProductId(),p)!=null)throw new IllegalArgumentException("Product ID already exists: "+p.getProductId());}
 public synchronized Optional<T> findById(int id){return Optional.ofNullable(products.get(id));}
 public synchronized List<T> getAll(){return new ArrayList<>(products.values());}
 public synchronized boolean remove(int id){return products.remove(id)!=null;}
}