package org.example.projectsecurity.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

@RequiredArgsConstructor

public class UserController {
    @GetMapping("/index")

    public String index() {
        return " Bu seyfe her kes ucun aciqdir:";
    }

    @GetMapping("/dashboard")

    public String dashboard() {
        return "Bu seyfeni yalniz login edenler ve Adminler gore biler :";
    }

    @GetMapping("/admin")
    public String adminPage() {
        return "Bu Seyfe Admine mexsusdur";
    }
}
