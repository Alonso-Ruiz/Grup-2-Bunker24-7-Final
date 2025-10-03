package Bunker.demo.Bunker.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DataController {

    @GetMapping("/inventory")
    public String showInventory(Model model) {
        model.addAttribute("products", new String[][] {
            {"1", "Producto A", "Categoría 1", "50"},
            {"2", "Producto B", "Categoría 2", "30"},
            {"3", "Producto C", "Categoría 1", "20"}
        });
        return "inventory";
    }

    @GetMapping("/reports")
    public String showReports() {
        return "reports";
    }

    @GetMapping("/settings")
    public String showSettings() {
        return "settings";
    }
}