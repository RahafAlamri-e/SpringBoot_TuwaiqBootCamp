package com.example.SpringBootFirstProject;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class welcomeController {

    @GetMapping("/name")
    public String name(){
        String name = "Rahaf";
        return "my name is: " + name;
    }

    @GetMapping("/age")
    public String age(){
        int age = 23;
        return "my age is: " + age;
    }

    @GetMapping("/checkStatus")
    public String checkStatus(){
        boolean status = true;
        if(status){
            return "Everything is OK";
        } else {
            return "Everything is not OK";
        }
    }

    @GetMapping("/health")
    public String health(){
        return "Server health is up and running";
    }

    @GetMapping("/names")
    public String[] names(){
        return new String[]{"Rahaf","hessah","rand","amal"};
    }

}
