package com.inventory.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.inventory.dao.ProductDAO;
import com.inventory.model.Product;

@Controller
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductDAO dao;

    @GetMapping
    public String list(Model model){
        model.addAttribute("products", dao.getAll());
        return "product-list";
    }

    @GetMapping("/add")
    public String form(Model model){
        model.addAttribute("product", new Product());
        return "product-form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Product p){
        dao.save(p);
        return "redirect:/products";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") int id, Model model){
        model.addAttribute("product", dao.getById(id));
        return "product-form";
    }

    @PostMapping("/update")
    public String update(@ModelAttribute Product p){
        dao.update(p);
        return "redirect:/products";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") int id){
        dao.delete(id);
        return "redirect:/products";
    }
    
    @GetMapping("/search")
    public String search(@RequestParam("keyword") String keyword, Model model){
        model.addAttribute("products", dao.search(keyword));
        return "product-list";
    }
}