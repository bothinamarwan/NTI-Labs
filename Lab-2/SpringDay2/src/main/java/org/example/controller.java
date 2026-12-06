package org.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

@Controller
public class controller {
    service service;

    public controller(service service , Repo repotry) {
        this.service = service;
        System.out.println("1ST Constructor");
    }

     @Autowired
    public controller(service service) {
        this.service = service;
        System.out.println("2ND Constructor");
    }
}


