package com.abra.dabra.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class BlockingController {

    // blocking controller example...
    @GetMapping("blocking")
    public List<String> greet() throws InterruptedException {
        List<String> stringList=List.of("hello","aabara", "ka","dabra ");
        List<String> demo=new ArrayList<>();
        for(String str:stringList){
            demo.add(str);
            System.out.println(str);
            Thread.sleep(2000);
        }
        return stringList;
    }
}
