package com.hnure.interactive.controller;

import com.hnure.interactive.models.Client;
import com.hnure.interactive.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.servlet.http.HttpServletRequest;
import java.util.Optional;


@Controller
@RequestMapping("user")
public class UserController {
    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/registration")
    public String registration(final Model model) {
        model.addAttribute("user", new Client());
        return "registration";
    }

    @PostMapping("/registration")
    public String registration(final Client client) {
        userService.registration(client);
        return "redirect:/user/login";
    }

    @PostMapping("/login")
    public Object login(final Client loginForm, final HttpServletRequest httpRequest) {
        Optional<Client> user = userService.login(loginForm.getTelephone(), loginForm.getPassword());
        user.ifPresent(value -> httpRequest.getSession().setAttribute("user", value));
        if (user.isPresent()) {
            return "redirect:/main";
        }
        httpRequest.getSession().setAttribute("error", "Невірний логін або пароль");
        return "redirect:/user/login";
    }

    @GetMapping("/login")
    public String login(final Model model) {
        model.addAttribute("user", new Client());
        return "authorization";
    }

    @GetMapping("/logout")
    public String logout(final HttpServletRequest httpServletRequest) {
        httpServletRequest.getSession().removeAttribute("user");
        return "redirect:/main";
    }
}
