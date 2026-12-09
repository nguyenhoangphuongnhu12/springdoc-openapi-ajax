package vn.iostar.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    @GetMapping({"/home", "/graphql-home"})
    public String homePage() {
        return "home";
    }
}