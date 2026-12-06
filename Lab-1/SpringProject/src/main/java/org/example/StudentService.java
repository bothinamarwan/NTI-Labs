package org.example;
import java.util.List;

import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.BeanFactoryAware;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.DisposableBean;
@Component

public class StudentService implements BeanNameAware, BeanFactoryAware, ApplicationContextAware ,  InitializingBean
   , DisposableBean{
    private StudentRepository repository; //studentservice needs to student reposrty
    //constructor injuction
    public StudentService(StudentRepository repository) {
        this.repository = repository;
        System.out.println("1. StudentService Instantiated");
    }
    public void addStudents(Student student){
        repository.Add(student);

    }
     public List<Student>
    getAllStudents(){
        return  repository.getAll();
     }
    @Override
    public void setBeanFactory(BeanFactory beanFactory) {
        System.out.println("BeanFactory received!");
    }
    @Override
    public void setBeanName(String name) {
        System.out.println("Bean name is: " + name);

    }
    @Override
    public void setApplicationContext(ApplicationContext applicationContext) {
        System.out.println("ApplicationContext received!");
    }
    @PostConstruct
    public void init() {
        System.out.println("@PostConstruct: StudentService initialized");
    }
    @Override
    public void afterPropertiesSet() {
        System.out.println("afterPropertiesSet: StudentService is ready");
    }
    public void customInit() {
        System.out.println("Custom Init Method called!");
    }
    @PreDestroy
    public void preDestroy() {
        System.out.println("@PreDestroy: StudentService is about to be destroyed");
    }
    @Override
    public void destroy() {
        System.out.println("DisposableBean: StudentService destroyed");
    }
    public void customDestroy() {
        System.out.println("Custom Destroy Method called!");
    }

}

