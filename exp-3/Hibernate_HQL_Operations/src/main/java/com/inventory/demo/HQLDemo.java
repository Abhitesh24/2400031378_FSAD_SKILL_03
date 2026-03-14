
package com.inventory.demo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import java.util.List;

import com.inventory.entity.Product;
import com.inventory.util.HibernateUtil;
import com.inventory.loader.ProductDataLoader;

public class HQLDemo {

 public static void main(String[] args){

  SessionFactory factory = HibernateUtil.getSessionFactory();
  Session session = factory.openSession();

  try{

   // Load sample data
   ProductDataLoader.loadSampleProducts(session);

   // HQL Sorting Example
   Query<Product> query =
   session.createQuery("FROM Product p ORDER BY p.price ASC",Product.class);

   List<Product> products=query.list();

   System.out.println("\nProducts Sorted by Price (ASC):");

   for(Product p:products){
    System.out.println(p);
   }

  }finally{
   session.close();
   factory.close();
  }
 }
}
