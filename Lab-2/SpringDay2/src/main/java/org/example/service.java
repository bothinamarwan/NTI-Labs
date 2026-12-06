package org.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

@Service
public class service {
    private Repo Repository;

    @Autowired //setter injuction
    public void setRepository(Repo Repository) {
        this.Repository = Repository;
    }

//    @Autowired // field injuction
//    private Repo Repository;

    public void sayHello() {
        System.out.println(Repository.getMessage());
    }
}
