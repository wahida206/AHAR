package com.example.aharweb;

import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class ChatController {

    @PostMapping("/chat")
    public Map<String, String> chat(
            @RequestBody Map<String, String> request) {

        String message = request.getOrDefault("message", "")
                .toLowerCase().trim();

        String reply;

        if (message.isEmpty()) {
            reply = "Please enter a message!";
        }

        else if (message.contains("hello")
                || message.contains("hi")
                || message.contains("hey")) {

            reply = "Hello! Welcome to AHAR - Taste of Bengal! "
                    + "I am your Food Assistant. "
                    + "Ask me about Bangladeshi food!";
        }

        else if (message.contains("traditional")
                || message.contains("famous food")
                || message.contains("bangladesh food")) {

            reply = "Here are 5 famous traditional foods of Bangladesh:\n\n"
                    + "1. Hilsa Fish - A national favourite, "
                    + "especially popular in Barishal.\n"
                    + "2. Kacchi Biryani - Famous in Old Dhaka.\n"
                    + "3. Bhuna Khichuri - A delicious rice and lentil dish.\n"
                    + "4. Panta Ilish - A traditional Bengali food.\n"
                    + "5. Chingri Malai Curry - A popular coconut-based prawn curry.";
        }

        else if (message.contains("dhaka")) {
            reply = "Famous foods of Dhaka include Kacchi Biryani, "
                    + "Bakarkhani, Morog Polao and Haji Biriyani. "
                    + "Old Dhaka is especially famous for its food culture.";
        }

        else if (message.contains("barishal")
                || message.contains("ilish")
                || message.contains("hilsa")) {

            reply = "Barishal is famous for Hilsa fish! "
                    + "You can enjoy Hilsa curry, "
                    + "Shorshe Ilish and Panta Ilish.";
        }

        else if (message.contains("recipe")
                || message.contains("how to cook")) {

            reply = "Here is a simple recipe idea for Bhuna Khichuri:\n\n"
                    + "Ingredients: Rice, lentils, onion, ginger, garlic, "
                    + "turmeric, chilli and spices.\n\n"
                    + "Method: Fry the onions and spices, add rice and lentils, "
                    + "pour in water and cook until soft. "
                    + "Serve hot with egg or beef curry!";
        }

        else if (message.contains("sweet")
                || message.contains("dessert")) {

            reply = "Popular Bangladeshi sweets include Roshogolla, "
                    + "Mishti Doi, Chomchom, Sandesh and Roshmalai.";
        }

        else if (message.contains("thank")) {
            reply = "You are welcome! Thank you for exploring "
                    + "Bangladeshi cuisine with AHAR!";
        }

        else {
            reply = "That's interesting! I am AHAR's Demo Food Assistant. "
                    + "You can ask me about traditional Bangladeshi foods, "
                    + "Dhaka's famous dishes, Hilsa fish, desserts or recipes.";
        }

        return Map.of("reply", reply);
    }
}
