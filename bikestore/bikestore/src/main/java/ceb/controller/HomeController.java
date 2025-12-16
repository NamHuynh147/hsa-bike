package ceb.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import ceb.model.Category;
import ceb.model.Product;
import ceb.service.BrandService;
import ceb.service.CategoryService;
import ceb.service.ProductService;

@Controller
public class HomeController {
    @Autowired
    BrandService brandService;
    @Autowired
    CategoryService categoryService;
    @Autowired
    ProductService productService;
    @GetMapping("/")
    String index(Model model, @RequestParam(name = "page", defaultValue = "1") int page){
        model.addAttribute(("brands"), brandService.getBrands());
        model.addAttribute("categories", categoryService.getCategories());
        Pageable pageable = PageRequest.of(page - 1, 30);
        model.addAttribute("list", productService.getProducts(pageable));
        return "home/index";
    }
    @GetMapping("/home/category/{id}")
    String category(@PathVariable int id, Model model, @RequestParam(name = "page", defaultValue = "1") int page){
        Category obj = categoryService.getCategory(id);
        model.addAttribute("obj", obj);
        model.addAttribute(("brands"), brandService.getBrands());
        model.addAttribute("categories", categoryService.getCategories());
        Pageable pageable = PageRequest.of(page - 1, 21);
        model.addAttribute("list", productService.getProductsByCategory(obj, pageable));
        return "home/category";
    }
     @GetMapping("/home/search")
    String search(String q, Model model){
        model.addAttribute(("brands"), brandService.getBrands());
        model.addAttribute("categories", categoryService.getCategories());
        model.addAttribute("list", productService.searchProduct(q));
        model.addAttribute("q", q);
        return "home/search";
    }
    @GetMapping("/home/details/{id}")
    String details(@PathVariable int id, Model model){
        Product obj = productService.getProduct(id);
        model.addAttribute("obj", obj);
        model.addAttribute(("brands"), brandService.getBrands());
        model.addAttribute("categories", categoryService.getCategories());
        model.addAttribute("list", productService.getProductsRelation(obj.getCategory(), id));
        return "home/details";
    }
      

}