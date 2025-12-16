package ceb.controller;

import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import ceb.model.Cart;
import ceb.model.CartRepository;
import ceb.model.Invoice;
import ceb.model.InvoiceRepository;
import ceb.service.MemberDetails;

@Controller
public class CartController {
    @Autowired
    CartRepository cartRepository;
    @Autowired
    InvoiceRepository invoiceRepository;
    @GetMapping("/cart/checkout")
    String checkout(Model model, @AuthenticationPrincipal MemberDetails memberDetails){
        model.addAttribute("list", cartRepository.findAll());
        Invoice obj = new Invoice();
        obj.setEmail(memberDetails.getUsername());
        obj.setGivenName(memberDetails.getGivenName());
        obj.setSurname(memberDetails.getSurname());
        model.addAttribute("obj", obj);
        return "cart/checkout";
    }
    @PostMapping("/cart/checkout")
    String checkout(Invoice obj, @AuthenticationPrincipal MemberDetails memberDetails){
        obj.setMemberId(memberDetails.getId());
        Random random = new Random();
        obj.setId(random.nextLong(9999999, 99999999999999L));
        invoiceRepository.addInvoice(memberDetails.getId(), obj.getId(), (short)1,
        obj.getGivenName(), obj.getSurname(),
        obj.getAddress(), obj.getPhone(), obj.getEmail());
        return "redirect:/invoice/details/" +obj.getId();
    }
    @PostMapping("/cart/add")
    String add(Cart obj, @AuthenticationPrincipal MemberDetails memberDetails){
        obj.setMemberId(memberDetails.getId());
        cartRepository.saveCart(obj.getMemberId(), obj.getProduct().getId(), obj.getQuantity());
        return "redirect:/cart";
    }
    @GetMapping("/cart")
    String index(Model model){
        model.addAttribute("list", cartRepository.findAll());
        return "cart/index";
    }
    //Trả về dạng json => RestAPI
    @ResponseBody
    @PostMapping("/cart/edit")
    boolean edit(Cart obj){
        try {
            cartRepository.edit(obj.getId(),obj.getQuantity());
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
