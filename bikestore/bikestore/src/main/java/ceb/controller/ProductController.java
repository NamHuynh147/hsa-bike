package ceb.controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import ceb.model.Product;
import ceb.service.BrandService;
import ceb.service.CategoryService;
import ceb.service.Helper;
import ceb.service.ProductService;




@Controller
public class ProductController {
    @Value("${file.upload-dir}") String uploadDir;
    @Autowired
    private ProductService productService;   
    @Autowired 
    private BrandService brandService;
    @Autowired
    private CategoryService categoryService;
    @GetMapping("/product/edit/{id}")
    String edit(@PathVariable int id, Model model) {
        model.addAttribute("obj", productService.getProduct(id));
        model.addAttribute("brands", brandService.getBrands());
        model.addAttribute("categories", categoryService.getCategories());
        return "/product/edit" ;
    }
    @PostMapping("/product/edit/{id}")
    String edit(@PathVariable Integer id, Product obj, @RequestParam("f") MultipartFile f, Model model) {
        if(id != null && f.getSize() > 0 && f.getOriginalFilename() != "") {
            Path root = Paths.get(uploadDir).toAbsolutePath().normalize();
            try {
                if(obj.getImageUrl() != null && obj.getImageUrl() != "") {
                    Path old = root.resolve(obj.getImageUrl());
                    if(Files.exists(old)){
                        Files.delete(old);
                    }
                }
                String name = f.getOriginalFilename();
                String ext = name.substring(name.lastIndexOf("."));
                String imageUrl = Helper.randomString(32 - ext.length()) + ext;
                Path path = root.resolve(imageUrl);
                f.transferTo(path.toFile());
                obj.setImageUrl(imageUrl);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        productService.save(obj);
        return "redirect:/product";
    }
    
    @GetMapping("/product")
    String index(Model model) {
        model.addAttribute("list", productService.getProducts());
        return "product/index";
    }   
    @PostMapping("/product/add")
    String add(Model model, Product obj, @RequestParam("f") MultipartFile f) {
        Path root = Paths.get(uploadDir).toAbsolutePath().normalize();
        String name = f.getOriginalFilename();
        String ext = name.substring(name.lastIndexOf("."));
        String imageUrl = Helper.randomString(32 - ext.length()) + ext;
        Path path = root.resolve(imageUrl);
        try {
            f.transferTo(path.toFile());
            obj.setImageUrl(imageUrl);
        } catch (IllegalStateException | IOException e) {
            e.printStackTrace();
        }
        productService.save(obj);
        return "redirect:/product";
    }
    @GetMapping("/product/add")
    String add (Model model) {
        model.addAttribute("obj", new Product());
        model.addAttribute("brands", brandService.getBrands());
        model.addAttribute("categories", categoryService.getCategories());
        return "product/add";
    }
    @GetMapping("/product/delete/{id}")
    String delete(@PathVariable int id, Model model) {
        model.addAttribute("obj", productService.getProduct(id));
        return "/product/delete";
    }
    @PostMapping("/product/delete/{id}")
    String delete(@PathVariable int id, Product obj) {
        if(obj.getImageUrl() != null && obj.getImageUrl() != "") {
            Path root = Paths.get(uploadDir).toAbsolutePath().normalize();
            Path old = root.resolve(obj.getImageUrl());
            if(Files.exists(old)){
                try {
                    Files.delete(old);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
        productService.delete(id);
        return "redirect:/product"; 
    }
}