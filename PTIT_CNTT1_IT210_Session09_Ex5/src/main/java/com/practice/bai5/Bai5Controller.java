package com.practice.bai5;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
public class Bai5Controller {
    @GetMapping("/")
    public String index() {
        return "index";
    }
}
