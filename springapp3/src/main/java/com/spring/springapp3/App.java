package com.spring.springapp3;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App 
{
    public static void main( String[] args ){
        System.out.println( "Hello World!" );
        
        ApplicationContext context=new ClassPathXmlApplicationContext("beans.xml");
    
       Laptop lp2= (Laptop)context.getBean("lp1");
       
       System.out.println(lp2.getBrand());
       System.out.println(lp2.getColor());
       System.out.println(lp2.getModel());
       System.out.println(lp2.getPrice());
        
    }
}
