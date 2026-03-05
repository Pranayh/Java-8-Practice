package com.java.lambda.StreamAPI;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FilterUsingStream {

   public static void main(String[] args) {

       // List out the Laptop under 70k

       // By using general tech of if else for loop(typical)

       List<Product>newList = new ArrayList<Product>();

       for(Product product : getProducts()){
           if(product.getPrice() < 70000.00){
               newList.add(product);
           }
       }

       for(Product product : newList){
           System.out.println(product);
       }


       System.out.println("USING STREAM API");

       // By Using StreamAPI by filter method

//       List<Product>list2= getProducts().stream().filter(product -> product.getPrice()< 70000.00).collect(Collectors.toList());
//       list2.forEach(System.out::println);

       // we can like this also
       getProducts().stream().filter(product -> product.getPrice()< 70000.00).forEach(System.out::println);

    }

    public static List<Product> getProducts() {
        List<Product> products = Arrays.asList(
                new Product(1, "Dell", 55000.00),
                new Product(2, "HP", 48000.00),
                new Product(3, "Lenovo", 62000.00),
                new Product(4, "Apple MacBook", 120000.00),
                new Product(5, "Asus", 72000.00)
        );
        return products;
    }

}

