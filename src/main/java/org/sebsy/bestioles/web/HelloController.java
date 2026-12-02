package org.sebsy.bestioles.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
//@RequestMapping("/hello")
class HelloController {
    //private final MessageService service;

    //public HelloController (MessageService service){
      //  this.servcie = service;
    //}

    @GetMapping("/hello")
    String hello(@RequestParam(defaultValue = "monde") String name) {
        return "Bonjour" + name;
    }
}