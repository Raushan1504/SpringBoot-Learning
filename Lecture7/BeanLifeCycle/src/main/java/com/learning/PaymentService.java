package com.learning;


import org.springframework.beans.factory.BeanNameAware;
import org.springframework.stereotype.Component;

@Component
public class PaymentService implements BeanNameAware {



   public void Pay(){
       System.out.println("Payment Done");
   }





    @Override
    public void setBeanName(String name) {


        System.out.println("Bean name is " + name);

    }

}
