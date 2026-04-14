package com.example.postmanDemo.controller;


import com.example.postmanDemo.response.StudentDataResopnse;
import com.example.postmanDemo.service.DemoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
public class controller {

    @Autowired
    private DemoService demoService;

    @GetMapping("/test")
    public String  getTest(){
        return "get from api";
    }

    @GetMapping("/test/getStudentDetails")
    public List<StudentDataResopnse> getTest1(){
        return demoService.getStudentDetails();
    }


    @GetMapping("/test2/{name}")
    public String  getTest2(@PathVariable(name = "name") String name1){
        return "get from api2"+name1;
    }

    @GetMapping("/test3")
    public String  getTest3(@RequestParam(defaultValue = "test") String name){
        return "get from api3"+name;
    }

    @PostMapping("/register")
    public String registerUser(@RequestParam Map<String, String> formData) {
        return "Received form: " + formData;
    }

}
