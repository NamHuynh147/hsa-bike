package ceb.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import ceb.model.LoginModel;
import ceb.model.Member;
import ceb.model.MemberRepository;
import ceb.model.Role;
import ceb.service.Helper;
import ceb.service.MemberDetails;

@Controller
public class AuthController {
    @Autowired
    private MemberRepository memberRepository;
    @Autowired
    private PasswordEncoder encoder;
    @GetMapping("/auth")
    String index(@AuthenticationPrincipal MemberDetails obj, Model model){
        model.addAttribute("obj", obj);
        return "auth/index";
    }
    @GetMapping("/auth/register")
    String register (Model model){
        model.addAttribute("obj", new Member());    
        return "auth/register";
    }  
    @PostMapping("/auth/register")
    String register(Model model, Member obj){
        obj.setId(Helper.randomString(32));
        obj.setRole(Role.Member);
        obj.setPassword(encoder.encode(obj.getPassword()));
        memberRepository.save(obj);
        return "redirect:/auth/login?register";
    }
    @GetMapping("/auth/login")
    String login(Model model){
        model.addAttribute("obj", new LoginModel());
        return"auth/login";
    }
}
