package web.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import web.model.User;
import web.service.UserService;

@Controller
public class UserController {
    
    private final UserService userService;
    
    public UserController(UserService userService) {
        this.userService = userService;
    }
    
    // 1️⃣ Список всех пользователей
    @GetMapping("/users")
    public String listUsers(Model model) {
        model.addAttribute("users", userService.getAllUsers());
        return "users";  // ищет users.jsp в /WEB-INF/views/
    }
    
    // 2️⃣ Форма добавления нового пользователя
    @GetMapping("/users/add")
    public String addUserForm() {
        return "addUser";
    }
    
    // 3️⃣ Добавление нового пользователя (POST)
    @PostMapping("/users/add")
    public String addUser(@RequestParam String name,
                          @RequestParam String lastName,
                          @RequestParam String email,
                          @RequestParam int age) {
        User user = new User(name, lastName, email, age);
        userService.saveUser(user);
        return "redirect:/users";
    }
    
    // 4️⃣ Форма редактирования пользователя
    @GetMapping("/users/edit")
    public String editUserForm(@RequestParam Long id, Model model) {
        User user = userService.getUserById(id);
        model.addAttribute("user", user);
        return "editUser";
    }
    
    // 5️⃣ Обновление пользователя (POST)
    @PostMapping("/users/edit")
    public String editUser(@RequestParam Long id,
                           @RequestParam String name,
                           @RequestParam String lastName,
                           @RequestParam String email,
                           @RequestParam int age) {
        User user = new User(name, lastName, email, age);
        user.setId(id);
        userService.updateUser(user);
        return "redirect:/users";
    }
    
    // 6️⃣ Удаление пользователя
    @GetMapping("/users/delete")
    public String deleteUser(@RequestParam Long id) {
        userService.deleteUser(id);
        return "redirect:/users";
    }
}
