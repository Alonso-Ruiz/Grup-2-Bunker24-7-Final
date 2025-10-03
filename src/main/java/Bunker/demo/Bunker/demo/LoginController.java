package Bunker.demo.Bunker.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    // Datos ficticios para autenticación
    private final String USERNAME = "admin";
    private final String PASSWORD = "1234";

    @GetMapping("/login")
    public String showLoginPage() {
        return "login"; 
    }

    @PostMapping("/login")
    public String handleLogin(@RequestParam String username, @RequestParam String password, Model model) {
        if (USERNAME.equals(username) && PASSWORD.equals(password)) {
            model.addAttribute("successMessage", "Ingreso correcto");
            return "redirect:/dashboard"; 
        } else {
            model.addAttribute("errorMessage", "Datos incorrectos");
            return "login"; 
        }
    }

    @GetMapping("/dashboard")
    public String showDashboard(Model model) {
        try {
            model.addAttribute("message", "Bienvenido al Dashboard");
            return "dashboard";
        } catch (Exception e) {
            model.addAttribute("error", "Ocurrió un error al cargar el Dashboard");
            return "error";
        }
    }
}