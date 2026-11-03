package com.learning;


import org.springframework.beans.factory.BeanNameAware;
import org.springframework.stereotype.Component;

@Component

public class UserService implements BeanNameAware {



    UserService(){

        System.out.println("User Called!!!!");
    }






    @Override
    public void setBeanName(String name) {


        System.out.println("Bean name is " + name);

    }
}
