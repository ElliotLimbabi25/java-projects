package proj.edu.pl.vistula.first_project_spring.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HelloController {

    @GetMapping("/")
    public String sayHello() {
        return "Hello Vistula, in my first Spring controller.";
    }
}
