package com.ptit.practiceexercise.controller;

import com.ptit.practiceexercise.dto.PetDto;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/pet")
public class PetController {

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("pet", new PetDto());
        return "add-pet-form";
    }

    // Xử lý dữ liệu Submit
    @PostMapping("/add")
    public String processAddPet(
            @Valid @ModelAttribute("pet") PetDto pet,
            BindingResult bindingResult,
            Model model
    ) {
        if (bindingResult.hasErrors()) {
            return "add-pet-form";
        }

        System.out.println("Lưu thành công! - Thú cưng: " + pet.getPetName());

        model.addAttribute("successMessage", "Thêm thú cưng thành công!");
        model.addAttribute("pet", new PetDto()); 
        return "add-pet-form"; 
    }
}