package com.hnure.interactive.controller;

import com.hnure.interactive.models.Category;
import com.hnure.interactive.models.Client;
import com.hnure.interactive.models.Transportation;
import com.hnure.interactive.services.TransportationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.servlet.http.HttpServletRequest;
import java.util.Optional;

@Controller
@RequestMapping("/order")
public class TransportationController {
    private final TransportationService transportationService;

    @Autowired
    public TransportationController(TransportationService transportationService) {
        this.transportationService = transportationService;
    }

    @GetMapping("/create")
    public String getCreate(final Model model) {
        model.addAttribute("transportation", new Transportation());
        model.addAttribute("category", new Category());
        return "zakaz";
    }

    @PostMapping("/create")
    public String addTransportation(final Transportation transportation, HttpServletRequest request) {
        Optional<Object> user = Optional.ofNullable(request.getSession().getAttribute("user"));
        if (user.isPresent()) {
            transportation.setClient((Client) user.get());
            transportationService.createTransportation(transportation);
            return "gratitude";
        } else {
            return "redirect:/user/login";
        }
    }

    @PostMapping("/price")
    public String checkPrice(final Transportation transportation, final String categoryName, Model model) {
        transportation.getCategory().setName(categoryName);
        Double price = transportationService.calculatePrice(transportation);
        model.addAttribute("price", price);
        return "zakaz :: price";
    }

    @GetMapping("")
    public String getTransportations(Model model, HttpServletRequest request) {
        Optional<Object> user = Optional.ofNullable(request.getSession().getAttribute("user"));
        if (user.isPresent()) {
            model.addAttribute("transportations", transportationService.getTransportations((Client) user.get()));
            return "transportations";
        } else {
            return "redirect:/user/login";
        }
    }
}
