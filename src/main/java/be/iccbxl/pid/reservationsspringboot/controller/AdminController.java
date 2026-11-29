package be.iccbxl.pid.reservationsspringboot.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Contrôleur du back-office : tableau de bord réservé à l'administrateur.
 * L'accès à /admin est protégé dans SpringSecurityConfig (rôle ADMIN).
 *
 * @author Julio Ramos do Carmo
 */
@Controller
public class AdminController {

    // Affiche le tableau de bord du back-office
    @GetMapping("/admin")
    public String index(Model model) {
        model.addAttribute("title", "Tableau de bord");

        return "admin/index";
    }
}