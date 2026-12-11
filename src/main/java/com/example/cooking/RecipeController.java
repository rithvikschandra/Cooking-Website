package com.example.cooking;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class RecipeController {
    private final RecipeRepository repository;
    public RecipeController(RecipeRepository repository) { this.repository = repository; }

    @GetMapping("/")
    public String home(@RequestParam(required = false) String q, Model model) {
        model.addAttribute("recipes", q != null && !q.isBlank()
            ? repository.findByTitleContainingIgnoreCaseOrCategoryContainingIgnoreCase(q, q)
            : repository.findAll());
        model.addAttribute("q", q == null ? "" : q);
        return "index";
    }
    @GetMapping("/recipes/new")
    public String newRecipe(Model model) {
        model.addAttribute("recipe", new Recipe());
        model.addAttribute("pageTitle", "Share a recipe");
        return "recipe-form";
    }
    @PostMapping("/recipes")
    public String create(@Valid @ModelAttribute Recipe recipe, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("pageTitle", "Share a recipe");
            return "recipe-form";
        }
        repository.save(recipe);
        return "redirect:/";
    }
    @GetMapping("/recipes/{id}")
    public String details(@PathVariable Long id, Model model) {
        model.addAttribute("recipe", repository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Recipe not found: " + id)));
        return "recipe-details";
    }
    @GetMapping("/recipes/{id}/edit")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("recipe", repository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Recipe not found: " + id)));
        model.addAttribute("pageTitle", "Edit recipe");
        return "recipe-form";
    }
    @PostMapping("/recipes/{id}")
    public String update(@PathVariable Long id, @Valid @ModelAttribute Recipe recipe,
                         BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("pageTitle", "Edit recipe");
            return "recipe-form";
        }
        recipe.setId(id);
        repository.save(recipe);
        return "redirect:/recipes/" + id;
    }
    @PostMapping("/recipes/{id}/delete")
    public String delete(@PathVariable Long id) {
        repository.deleteById(id);
        return "redirect:/";
    }
}
