package com.example.aharweb;

import com.example.aharweb.entity.Food;
import com.example.aharweb.entity.Category;
import com.example.aharweb.entity.CustomerOrder;

import com.example.aharweb.repository.CategoryRepository;
import com.example.aharweb.repository.FoodRepository;

import com.example.aharweb.service.FoodService;
import com.example.aharweb.service.OrderService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PathVariable;

import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AdminController {

    private final FoodService foodService;
    private final OrderService orderService;
    private final CategoryRepository categoryRepository;
    private final FoodRepository foodRepository;

    public AdminController(
            FoodService foodService,
            OrderService orderService,
            CategoryRepository categoryRepository,
            FoodRepository foodRepository) {

        this.foodService = foodService;
        this.orderService = orderService;
        this.categoryRepository = categoryRepository;
        this.foodRepository = foodRepository;
    }

    // Admin Dashboard
    @GetMapping("/admin")
    public String adminDashboard(Model model) {

        model.addAttribute("totalFoods",
                foodService.getAllFoods().size());

        model.addAttribute("foods",
                foodService.getAllFoods());

        model.addAttribute("totalOrders",
                orderService.getAllOrders().size());

        return "admin/dashboard";
    }

    // Add Food Page
    @GetMapping("/admin/foods/add")
    public String addFoodPage(Model model) {

        model.addAttribute("food", new Food());
        model.addAttribute("categories",
                categoryRepository.findAll());

        return "admin/add-food";
    }

    // Save New Food
    @PostMapping("/admin/foods/save")
    public String saveFood(
            @ModelAttribute("food") Food food,
            @RequestParam("categoryId") Long categoryId,
            RedirectAttributes redirectAttributes) {

        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Invalid category ID"));

        food.setCategory(category);
        foodService.saveFood(food);

        redirectAttributes.addFlashAttribute(
                "successMessage", "Food added successfully!");

        return "redirect:/admin";
    }

    // Edit Food Page
    @GetMapping("/admin/foods/edit/{id}")
    public String editFoodPage(
            @PathVariable Long id,
            Model model) {

        Food food = foodRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Food not found"));

        model.addAttribute("food", food);
        model.addAttribute("categories",
                categoryRepository.findAll());

        return "admin/edit-food";
    }

    // Update Food
    @PostMapping("/admin/foods/update")
    public String updateFood(
            @ModelAttribute("food") Food food,
            @RequestParam("categoryId") Long categoryId,
            RedirectAttributes redirectAttributes) {

        Food existingFood = foodRepository.findById(food.getId())
                .orElseThrow(() ->
                        new IllegalArgumentException("Food not found"));

        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Invalid category ID"));

        existingFood.setName(food.getName());
        existingFood.setDescription(food.getDescription());
        existingFood.setPrice(food.getPrice());
        existingFood.setImage(food.getImage());
        existingFood.setAvailable(food.isAvailable());
        existingFood.setCategory(category);

        foodService.saveFood(existingFood);

        redirectAttributes.addFlashAttribute(
                "successMessage", "Food updated successfully!");

        return "redirect:/admin";
    }

    // View All Orders
    @GetMapping("/admin/orders")
    public String viewOrders(Model model) {

        model.addAttribute("orders",
                orderService.getAllOrders());

        return "admin/orders";
    }

    // View Order Details
    @GetMapping("/admin/orders/details/{id}")
    public String orderDetails(
            @PathVariable Long id,
            Model model) {

        CustomerOrder order = orderService.getAllOrders()
                .stream()
                .filter(o -> o.getId().equals(id))
                .findFirst()
                .orElseThrow(() ->
                        new IllegalArgumentException("Order not found"));

        model.addAttribute("order", order);

        return "admin/order-details";
    }

    @PostMapping("/admin/foods/delete/{id}")
    public String deleteFood(@PathVariable Long id) {
        foodService.deleteFood(id);
        return "redirect:/admin";
    }

    // Update Order Status
    @PostMapping("/admin/orders/update-status")
    public String updateOrderStatus(
            @RequestParam Long id,
            @RequestParam String status,
            RedirectAttributes redirectAttributes) {

        if (!java.util.Arrays.asList(
                "Pending", "Processing", "Delivered", "Cancelled"
        ).contains(status)) {
            throw new IllegalArgumentException("Invalid order status");
        }

        orderService.updateOrderStatus(id, status);

        redirectAttributes.addFlashAttribute(
                "successMessage", "Order status updated successfully!");

        return "redirect:/admin/orders";
    }
}
