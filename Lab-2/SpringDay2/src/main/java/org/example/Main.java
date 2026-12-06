package org.example;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        var context =
                new AnnotationConfigApplicationContext(AppConfig.class);
        //controller controller =
          //      context.getBean(controller.class);
        Repo Repo =
                context.getBean(Repo.class);

        //System.out.println(controller);
        System.out.println(Repo);

        //System.out.println(context.getBean(test.class));


        }
    }

