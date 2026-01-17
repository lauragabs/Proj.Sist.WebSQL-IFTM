package test.gest.finan.gestaoresidencial.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    // Exibir a página inicial
    @GetMapping("/")
    public String home() {
        return "home";
    }

}
