package exercice_mr_ly.exercice_spring.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")

public class TestController {
    public class testController {

        @GetMapping("/hello")
        public String hello(@
                                    AuthenticationPrincipal String username) {
            return "Hello, " + username + " — you accessed a protected endpoint!";
        }
    }
}
