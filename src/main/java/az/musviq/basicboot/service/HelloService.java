package az.musviq.basicboot.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;

@Service
public class HelloService {

    public String  sayHello(){
        return "Hello world";
    }
}
