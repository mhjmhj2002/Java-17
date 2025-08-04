package com.example.usercrud.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.usercrud.model.Users;
import com.example.usercrud.repository.UserRepository;

@Controller
@RequestMapping("/users")
public class UserController {
    private final UserRepository repo;
    public UserController(UserRepository repo) { this.repo = repo; }

    @GetMapping public String listUsers(Model m) {
        m.addAttribute("users", repo.findAll()); return "users";
    }
    @GetMapping("/new") public String newUserForm(Model m) {
        m.addAttribute("user", new Users()); return "user-form";
    }
    @PostMapping public String saveUser(Users user) {
        repo.save(user); return "redirect:/users";
    }
    @GetMapping("/edit/{id}") public String editUser(@PathVariable Long id, Model m) {
        m.addAttribute("user", repo.findById(id).orElseThrow()); return "user-form";
    }
    @PostMapping("/{id}") public String updateUser(@PathVariable Long id, Users user) {
        user.setId(id); repo.save(user); return "redirect:/users";
    }
    @GetMapping("/delete/{id}") public String deleteUser(@PathVariable Long id) {
        repo.deleteById(id); return "redirect:/users";
    }
}