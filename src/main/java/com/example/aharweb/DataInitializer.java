package com.example.aharweb;

import com.example.aharweb.entity.Category;
import com.example.aharweb.entity.Food;
import com.example.aharweb.repository.CategoryRepository;
import com.example.aharweb.repository.FoodRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;

@Component
public class DataInitializer implements CommandLineRunner {

    private final CategoryRepository categoryRepository;
    private final FoodRepository foodRepository;

    private final Map<String, Category> categoryCache = new HashMap<>();

    public DataInitializer(CategoryRepository categoryRepository,
                           FoodRepository foodRepository) {
        this.categoryRepository = categoryRepository;
        this.foodRepository = foodRepository;
    }

    @Override
    @Transactional
    public void run(String... args) {

        // Prevent duplicate food insertion
        if (foodRepository.count() > 0) {
            System.out.println("AHAR food data already exists. Skipping initialization.");
            return;
        }

        // RICE
        seed("rice",
                new FoodData("Plain Rice", "Freshly cooked traditional white rice.", 60, "plain-rice.jpg"),
                new FoodData("Plain Polao", "Fragrant rice cooked with ghee and spices.", 120, "plain-polao.jpg"),
                new FoodData("Ghee Rice", "Aromatic rice prepared with pure ghee.", 150, "ghee-rice.jpg"),
                new FoodData("Beef Polao", "Flavourful rice cooked with tender beef.", 280, "beef-polao.jpg")
        );

        // KHICHURI
        seed("khichuri",
                new FoodData("Bhuna Khichuri", "Rice and lentils cooked with roasted spices.", 150, "bhuna-khichuri.jpg"),
                new FoodData("Letka Khichuri", "Soft and creamy traditional khichuri.", 130, "letka-khichuri.jpg"),
                new FoodData("Beef Khichuri", "Rich khichuri served with tender beef.", 290, "beef-khichuri.jpg"),
                new FoodData("Chicken Khichuri", "Aromatic khichuri cooked with chicken.", 230, "chicken-khichuri.jpg")
        );

        // BIRYANI
        seed("biryani",
                new FoodData("Kacchi Biryani", "Traditional dum-cooked rice with marinated meat.", 350, "kacchi-biryani.jpg"),
                new FoodData("Beef Biryani", "Spiced rice served with tender beef.", 300, "beef-biryani.jpg"),
                new FoodData("Chicken Biryani", "Flavourful biryani prepared with chicken.", 260, "chicken-biryani.jpg"),
                new FoodData("Morog Polao", "Traditional chicken polao with aromatic spices.", 300, "morog-polao.jpg")
        );

        // TEHARI
        seed("tehari",
                new FoodData("Beef Tehari", "Dhakaiya-style rice cooked with beef and mustard oil.", 220, "beef-tehari.jpg"),
                new FoodData("Chicken Tehari", "Traditional spiced rice cooked with tender chicken.", 180, "chicken-tehari.jpg"),
                new FoodData("Mutton Tehari", "Aromatic rice prepared with tender mutton.", 280, "mutton-tehari.jpg"),
                new FoodData("Aloo Beef Tehari", "Beef tehari cooked with potatoes and spices.", 240, "aloo-tehari.jpg"),
                new FoodData("Egg Tehari", "Flavorful tehari prepared with egg.", 160, "egg-tehari.jpg"),
                new FoodData("Special Beef Tehari", "Special beef tehari with extra meat.", 280, "special-beef-tehari.jpg"),
                new FoodData("Old Dhaka Style Tehari", "Traditional Old Dhaka style tehari.", 250, "old-dhaka-tehari.jpg"),
                new FoodData("Kacchi-Style Tehari", "Special tehari inspired by traditional kacchi.", 300, "kacchi-style-tehari.jpg")
        );

        // FISH
        seed("fish",
                new FoodData("Shorshe Ilish", "Hilsa fish cooked in mustard paste.", 550, "shorshe-ilish.jpg"),
                new FoodData("Ilish Bhapa", "Steamed hilsa with mustard and green chilli.", 500, "ilish-bhapa.jpg"),
                new FoodData("Rui Fish Curry", "Traditional Bengali rohu fish curry.", 250, "rui-fish-curry.jpg"),
                new FoodData("Chingri Malaikari", "Prawns cooked in creamy coconut gravy.", 450, "chingri-malaikari.jpg")
        );

        // MEAT
        seed("meat",
                new FoodData("Beef Kala Bhuna", "Slow-cooked beef with roasted spices.", 350, "beef-kala-bhuna.jpg"),
                new FoodData("Beef Curry", "Traditional Bengali beef curry.", 280, "beef-curry.jpg"),
                new FoodData("Mutton Curry", "Tender mutton cooked with aromatic spices.", 380, "mutton-curry.jpg"),
                new FoodData("Beef Bhuna", "Rich and spicy beef preparation.", 320, "beef-bhuna.jpg")
        );

        // CHICKEN
        seed("chicken",
                new FoodData("Chicken Roast", "Traditional chicken roast with rich gravy.", 180, "chicken-roast.jpg"),
                new FoodData("Chicken Curry", "Homestyle chicken curry with spices.", 150, "chicken-curry.jpg"),
                new FoodData("Chicken Rezala", "Mild and creamy chicken preparation.", 220, "chicken-rezala.jpg"),
                new FoodData("Chicken Jhal Fry", "Spicy fried chicken with onions and spices.", 190, "chicken-jhal-fry.jpg")
        );

        // BHORTA
        seed("bhorta",
                new FoodData("Aloo Bhorta", "Mashed potato with onion, chilli and mustard oil.", 50, "aloo-bhorta.jpg"),
                new FoodData("Begun Bhorta", "Roasted eggplant mashed with spices.", 60, "begun-bhorta.jpg"),
                new FoodData("Shutki Bhorta", "Traditional mashed dry fish with chilli.", 100, "shutki-bhorta.jpg"),
                new FoodData("Tomato Bhorta", "Roasted tomato mashed with mustard oil.", 50, "tomato-bhorta.jpg")
        );

        // VAJI
        seed("vaji",
                new FoodData("Begun Bhaji", "Crispy fried eggplant slices.", 60, "begun-bhaji.jpg"),
                new FoodData("Aloo Bhaji", "Fried potato with traditional spices.", 50, "aloo-bhaji.jpg"),
                new FoodData("Potol Bhaji", "Fresh pointed gourd cooked with spices.", 70, "potol-bhaji.jpg"),
                new FoodData("Mixed Vegetable Bhaji", "Seasonal vegetables cooked together.", 90, "mixed-vegetable-bhaji.jpg")
        );

        // PITHA
        seed("pitha",
                new FoodData("Bhapa Pitha", "Steamed rice cake with coconut and jaggery.", 40, "bhapa-pitha.jpg"),
                new FoodData("Chitoi Pitha", "Traditional soft rice cake.", 30, "chitoi-pitha.jpg"),
                new FoodData("Patishapta", "Rice crepe filled with coconut and jaggery.", 60, "patishapta.jpg"),
                new FoodData("Puli Pitha", "Rice dumpling filled with sweet coconut.", 50, "puli-pitha.jpg")
        );

        // SWEETS
        seed("sweets",
                new FoodData("Roshogolla", "Soft and juicy traditional Bengali sweet.", 30, "roshogolla.jpg"),
                new FoodData("Rasmalai", "Soft sweet balls served in creamy milk.", 60, "rasmalai.jpg"),
                new FoodData("Kachagolla", "Famous soft milk-based sweet.", 50, "kachagolla.jpg"),
                new FoodData("Chomchom", "Traditional sweet with a rich milky flavour.", 50, "chomchom.jpg")
        );

        // SNACKS
        seed("snacks",
                new FoodData("Singara", "Crispy pastry filled with spiced potato.", 20, "singara.jpg"),
                new FoodData("Samosa", "Fried pastry with savoury filling.", 25, "samosa.jpg"),
                new FoodData("Piyaju", "Crispy lentil fritters with onion and spices.", 20, "piyaju.jpg"),
                new FoodData("Fuchka", "Crispy shells filled with spicy mixture.", 100, "fuchka.jpg")
        );

        // DAL
        seed("dal",
                new FoodData("Masoor Dal", "Everyday red lentil soup.", 50, "masoor-dal.jpg"),
                new FoodData("Moong Dal", "Aromatic yellow mung lentil preparation.", 70, "moong-dal.jpg"),
                new FoodData("Cholar Dal", "Traditional Bengal gram lentils.", 80, "cholar-dal.jpg"),
                new FoodData("Garlic Dal", "Lentils flavoured with fried garlic.", 65, "garlic-dal.jpg")
        );

        // VEGETABLES
        seed("vegetables",
                new FoodData("Mixed Vegetable Curry", "Seasonal vegetables cooked with spices.", 100, "mixed-vegetable-curry.jpg"),
                new FoodData("Labra", "Traditional mixed vegetable preparation.", 120, "labra.jpg"),
                new FoodData("Shukto", "Traditional mixed vegetable dish.", 130, "shukto.jpg"),
                new FoodData("Lau Ghonto", "Bottle gourd cooked with traditional spices.", 90, "lau-ghonto.jpg")
        );

        // DRINKS
        seed("drinks",
                new FoodData("Milk Tea", "Traditional Bangladeshi milk tea.", 30, "milk-tea.jpg"),
                new FoodData("Borhani", "Spiced yoghurt drink served with rich meals.", 80, "borhani.jpg"),
                new FoodData("Lassi", "Refreshing yoghurt-based drink.", 100, "lassi.jpg"),
                new FoodData("Fresh Lemon Juice", "Fresh lemon drink with a refreshing taste.", 50, "fresh-lemon-juice.jpg")
        );

        // PICKLES AND CHUTNEYS
        seed("pickles-chutneys",
                new FoodData("Mango Pickle", "Traditional tangy mango pickle.", 60, "mango-pickle.jpg"),
                new FoodData("Olive Pickle", "Sour and spicy olive pickle.", 70, "olive-pickle.jpg"),
                new FoodData("Tomato Chutney", "Sweet and tangy tomato chutney.", 60, "tomato-chutney.jpg"),
                new FoodData("Tamarind Chutney", "Tangy tamarind chutney with spices.", 50, "tamarind-chutney.jpg")
        );

        System.out.println("AHAR food data inserted successfully!");
        System.out.println("Total food items: " + foodRepository.count());
    }

    private void seed(String categoryName, FoodData... foods) {

        Category category = categoryCache.computeIfAbsent(
                categoryName,
                name -> categoryRepository.findAll().stream()
                        .filter(c -> c.getName().equalsIgnoreCase(name))
                        .findFirst()
                        .orElseGet(() -> categoryRepository.save(
                                new Category(name, name, null)
                        ))
        );

        for (FoodData data : foods) {
            Food food = new Food(
                    data.name(),
                    data.description(),
                    data.price(),
                    data.image(),
                    true,
                    category
            );

            foodRepository.save(food);
        }
    }

    private record FoodData(
            String name,
            String description,
            double price,
            String image
    )  {}
}
