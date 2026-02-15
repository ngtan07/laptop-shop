package com.example.laptopshop.controller.admin;

import java.util.List;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.laptopshop.domain.Role;
import com.example.laptopshop.domain.User;
import com.example.laptopshop.service.UploadService;
import com.example.laptopshop.service.UserService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

@Controller
public class UserController {
    private final UserService userService;
    private final UploadService uploadService;
    private final PasswordEncoder passwordEncoder;

    public UserController(UserService userService,
            UploadService uploadService,
            PasswordEncoder passwordEncoder) {
        this.userService = userService;
        this.uploadService = uploadService;
        this.passwordEncoder = passwordEncoder;
    }

    // List User Page
    @GetMapping("/admin/user")
    public String getAllUserPage(Model model) {
        List<User> userList = this.userService.getAllUsers();
        model.addAttribute("userList", userList);
        return "admin/user/listUser";
    }

    // User Detail Page
    @GetMapping("/admin/user/{id}")
    public String postUserDetailPage(Model model, @PathVariable long id) {
        User user = this.userService.getUserById(id);

        model.addAttribute("user", user);
        return "/admin/user/detailUser";
    }

    // Create User Page
    @GetMapping("/admin/user/create")
    public String createUserPage(Model model) {
        model.addAttribute("newUser", new User());
        return "admin/user/createUser";
    }

    // Insert a user new create
    @PostMapping("/admin/user/create")
    public String createUserPage(
            @ModelAttribute("newUser") User newUser,
            @RequestParam("avatarFile") MultipartFile file) {

        String avatarUrl = this.uploadService.saveUpLoadFile(file, "avatar");
        String hashPassword = this.passwordEncoder.encode(newUser.getPassword());
        Role role = this.userService.getRoleByName(newUser.getRole().getName());

        if (!avatarUrl.isEmpty()) {
            newUser.setAvatar(avatarUrl);
        } else {
            newUser.setAvatar("https://cdn-icons-png.freepik.com/512/3607/3607444.png");
        }

        newUser.setPassword(hashPassword);
        newUser.setRole(role);

        this.userService.handleSaveUser(newUser);
        return "redirect:/admin/user";
    }

    // Update User Page
    @GetMapping("/admin/user/update/{id}")
    public String getUpdateUserPage(Model model, @PathVariable long id) {
        User updateUser = this.userService.getUserById(id);

        model.addAttribute("updateUser", updateUser);
        return "admin/user/updateUser";
    }

    // Update a user
    @PostMapping("/admin/user/update")
    public String postUpdateUser(@ModelAttribute("updateUser") User updateUser) {
        User user = this.userService.getUserById(updateUser.getId());
        if (user != null) {
            user.setAddress(updateUser.getAddress());
            user.setFullName(updateUser.getFullName());
            user.setPhone(updateUser.getPhone());

            this.userService.handleSaveUser(user);
        }

        return "redirect:/admin/user";
    }

    // Delete User Page
    @GetMapping("/admin/user/delete/{id}")
    public String getDeleteUserPage(Model model, @PathVariable long id) {
        User deleteUser = this.userService.getUserById(id);

        model.addAttribute("deleteUser", deleteUser);
        return "admin/user/deleteUser";
    }

    // Delete a user
    @PostMapping("/admin/user/delete")
    public String postDeleteUser(@ModelAttribute("deleteUser") User deleteUser) {
        this.userService.deleteUserById(deleteUser.getId());
        return "redirect:/admin/user";
    }

}
