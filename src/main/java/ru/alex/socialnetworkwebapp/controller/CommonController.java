package ru.alex.socialnetworkwebapp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class CommonController {

    @GetMapping("/")
    public String redirectToMainPage(){
        return "redirect:/posts";
    }

    @GetMapping("/posts")
    public String getMainPage(){
        return "main-page";
    }

    @GetMapping("/posts/{id}")
    public String getPostDetailsPage(@PathVariable int id){
        return "details-page";
    }

}
