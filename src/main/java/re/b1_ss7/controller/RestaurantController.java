package re.b1_ss7.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import re.b1_ss7.model.RestaurantProfile;

@Controller
public class RestaurantController {

    @GetMapping("/merchant/update-profile")
    public String showUpdateForm(Model model) {
        model.addAttribute("profile", new RestaurantProfile());
        return "profile";
    }

    @PostMapping("/merchant/update-profile")
    public String updateProfile(@ModelAttribute("profile") RestaurantProfile profile) {
        System.out.println("Tên quán: " + profile.getName());
        System.out.println("Trạng thái hoạt động: " + profile.isActive());
        return "success";
    }
}
