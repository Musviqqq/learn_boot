package az.musviq.basicboot.controller;

import az.musviq.basicboot.service.HelloService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@org.springframework.web.bind.annotation.RestController
@RequestMapping("/v1/api")
public class RestController {

    @Autowired
    private HelloService helloService;

    @GetMapping
    public String sayHello(){
      return  helloService.sayHello();
    }
}
