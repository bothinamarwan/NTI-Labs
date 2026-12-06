package org.example;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.FilterType;

@Configuration
@ComponentScan(
        basePackages = "org.example",
        includeFilters = {
                @ComponentScan.Filter(
                        type = FilterType.ANNOTATION,
                       classes = Repo.class
                           //pattern = ".*R.*"
               )
      }

//excludeFilters = {
//@ComponentScan.Filter(
//        type = FilterType.ANNOTATION,
//        classes = Annotation1.class
//)
//    }
)
public class AppConfig {

    @Bean

    public test t1()
    {
        return new test();
    }
}
