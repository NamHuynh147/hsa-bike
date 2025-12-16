package ceb.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import ceb.model.MemberRepository;

@Controller
public class MemberController {
    @Autowired
    private MemberRepository memberRepository;
    @GetMapping("/member")
    String index(Model model){
        model.addAttribute("list", memberRepository.findAll());
        return "member/index";
    }
    @PostMapping("/member/role/{id}")
    String role(@PathVariable String id, ceb.model.Member obj){
        memberRepository.updateRole(id, obj.getRole());
        return "redirect:/member";
    }
}