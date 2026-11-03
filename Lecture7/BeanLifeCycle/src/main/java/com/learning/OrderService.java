package com.learning;

import org.springframework.beans.factory.BeanNameAware;
import org.springframework.stereotype.Component;

@Component
public class OrderService implements BeanNameAware {


    private PaymentService paymentservice;


    public OrderService(PaymentService paymentService){
         this.paymentservice = paymentService;
    }


    public void place_Order(){
        System.out.println("Order Placed");
    }

    @Override
    public void setBeanName(String name) {


        System.out.println("Bean name is " + name);

    }


}
