package org.example;

import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.stereotype.Component;

@Component
public class MyBeanPostProcessor implements BeanPostProcessor {

    @Override
    public Object postProcessBeforeInitialization(
            Object bean, String beanName) {

        if (beanName.equals("studentService")) {
            System.out.println("Before Initialization: " + beanName);
        }

        return bean;
    }
    @Override
    public Object postProcessAfterInitialization(Object bean, String beanName) {
        if (beanName.equals("studentService")) {
            System.out.println("After Initialization: " + beanName);
        }
        return bean;
    }
}