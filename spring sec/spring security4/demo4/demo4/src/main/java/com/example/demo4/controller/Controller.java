package com.example.demo4.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {

    @GetMapping("testing")
    public ResponseEntity<String> getTesting(){
        return ResponseEntity.status(HttpStatus.OK).body("testing");
    }
    @GetMapping("testing1")
    public ResponseEntity<String> getTesting1(){
        return ResponseEntity.status(HttpStatus.OK).body("testing1");
    }
    @GetMapping("testing2")
    public ResponseEntity<String> getTesting2(){
        return ResponseEntity.status(HttpStatus.OK).body("testing2");
    }
    @GetMapping("testing3")
    public ResponseEntity<String> getTesting3(){
        return ResponseEntity.status(HttpStatus.OK).body("testing3");
    }
}
