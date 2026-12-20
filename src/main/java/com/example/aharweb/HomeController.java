package com.example.aharweb;

import com.example.aharweb.service.FoodService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class HomeController {

    private final FoodService foodService;

    public HomeController(FoodService foodService) {
        this.foodService = foodService;
    }

    @GetMapping({"/", "/welcome"})
    public String welcomePage() {
        return "index";
    }

    @GetMapping("/home")
    public String home(Model model) {
        model.addAttribute("foods", foodService.getAllFoods());
        return "home";
    }

    @GetMapping("/categories")
    public String categories() {
        return "redirect:/home#categories";
    }

    @GetMapping("/category/{categoryName}")
    public String category(@PathVariable String categoryName, Model model) {

        String category = categoryName.toLowerCase().trim();

        model.addAttribute("categoryName", category);
        model.addAttribute("foods",
                foodService.getFoodsByCategory(category));

        return "category";
    }

    @GetMapping("/contact")
    public String contact() {
        return "contact";
    }

    @GetMapping("/profile")
    public String profile() {
        return "profile";
    }

    @GetMapping("/spin")
    public String spinPage() {
        return "spin";
    }

    @GetMapping("/checkout")
    public String checkout() {
        return "checkout";
    }
}
