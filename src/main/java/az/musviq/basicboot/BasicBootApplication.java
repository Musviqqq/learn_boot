package az.musviq.basicboot;

import az.musviq.basicboot.model.Student;
import az.musviq.basicboot.service.StudentService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.support.ClassPathXmlApplicationContext;

@SpringBootApplication
public class BasicBootApplication {

    public static void main(String[] args) {
        SpringApplication.run(BasicBootApplication.class, args);

        var context = new ClassPathXmlApplicationContext("contex.xml");
        StudentService service = context.getBean("studentService",StudentService.class);
        service.display();

        Student studentBean=context.getBean("student",Student.class);
        System.out.println(studentBean.getName());
    }

}
