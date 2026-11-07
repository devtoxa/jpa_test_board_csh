package com.example.jpa_test_board_csh.controller;

import com.example.jpa_test_board_csh.entity.User;
import com.example.jpa_test_board_csh.service.UserService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    //가입, 수정
    @GetMapping("/user")
    public String getUser(HttpSession session, Model model) {
//        User u = (User) session.getAttribute("user");
        System.out.println("user_update");
        return "/user/user";
    }

    @PostMapping("/user")
    @ResponseBody
    public String postSave(@RequestBody User user, HttpSession session) {
        User uf = userService.findByUserId(user.getUserId());
        if (uf != null) {
            return "already";
        } else {
            User u = userService.save(user);
            session.setAttribute("user", u);
            if (u != null) return "success";
            else return "fail";
        }
    }

    @GetMapping("/login")
    public String getLogin() {
        return "/user/login";
    }

    @GetMapping("/logout")
    public String getLogin(HttpSession session) {
        session.invalidate();
        return "redirect:/boards";
    }

    @PostMapping("/login")
    @ResponseBody
    public String login(@RequestBody User user, HttpSession session) {
        User u = userService.findByUserId(user.getUserId());
        if (u == null) return "no"; //회원아님
        if (!user.getPassword().equals(u.getPassword())) return "fail";  //비번오류
        session.setAttribute("user", u);
        System.out.println(u.getUserId());
        return "success";
    }

    @PutMapping("/user")
    @ResponseBody
    public ResponseEntity<String> putUser(@RequestBody User user, HttpSession session) {
        User sessionUser = (User) session.getAttribute("user");
        sessionUser.getUserId();
        user.setUserId(sessionUser.getUserId());
        User updatedUser = userService.update(user);
//        session.invalidate();
        session.setAttribute("user",updatedUser);
        return ResponseEntity.ok().body("success");
    }
}

