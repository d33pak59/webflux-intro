package com.abra.dabra.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

@RestController
public class NonBlockingController {

    // flux help us to write non blocking code.
    /*
    01. Like what flux
    flux is a publisher which emit details in range of (1 to n) and the

    if there is list then we need to write flux not mono .
    - there are many ways to create flux
    */
    @GetMapping("/nonblocking")
    public Flux<String> nonblocking() throws InterruptedException {
        List<String> StringList=List.of("Ram","Sita","Geeta","Sarita","Mahesh","Suresh");

        Flux<String> publisher=Flux.fromIterable(StringList).delayElements(Duration.ofSeconds(2)).log();

        return publisher;
    }
}
