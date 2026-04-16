package org.example.session09b2.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class homePageController {
    @GetMapping("/home")
    public String homePage(@CookieValue(value = "guest_name", defaultValue = "khách lạ") String guestName, Model model) {
        if("khách lạ".equals(guestName)){
            model.addAttribute("message", "Chào khách lạ");
        }else{
            model.addAttribute("message", "Chào mừng " + guestName+ " trở lại");
        }
        return "home-page";
    }
}
