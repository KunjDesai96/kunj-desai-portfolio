package com.kunj.portfolio.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class FrontendController {

    // Forward root
    @RequestMapping("/")
    public String index() {
        return "forward:/index.html";
    }

    // Forward all non-API paths (React Router support)
    @RequestMapping("/{path:[^\\.]*}")
    public String forward() {
        return "forward:/index.html";
    }
}



