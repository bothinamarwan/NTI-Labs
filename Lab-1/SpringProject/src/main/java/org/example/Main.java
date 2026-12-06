package org.example;
import org.springframework.context.support.GenericApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
public class Main {
    static void main() {
        var context = new ClassPathXmlApplicationContext("beans.xml");
        StudentRepository repository =
                context.getBean("studentRepository", StudentRepository.class);

        StudentService service =
                context.getBean("studentService", StudentService.class);

        StudentController controller =
                context.getBean("studentController", StudentController.class);

        System.out.println(repository);
        System.out.println(service);
        System.out.println(controller);
        context.close();
        //-------------------------------------------way2----------
        //var context = new GenericApplicationContext();
//        context.registerBean(StudentRepository.class);
//        context.registerBean(StudentService.class);
//        context.registerBean(StudentController.class);

        //context.refresh();
//        StudentRepository repo = context.getBean(StudentRepository.class);
//        System.out.println(repo);
//        StudentService service = context.getBean(StudentService.class);
//
//        System.out.println(service);
//
//        StudentController controller =
//                context.getBean(StudentController.class);
//
//        System.out.println(controller);

        }
    }

