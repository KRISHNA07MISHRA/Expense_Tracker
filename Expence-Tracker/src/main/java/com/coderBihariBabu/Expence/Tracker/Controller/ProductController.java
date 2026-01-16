package com.coderBihariBabu.Expence.Tracker.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.coderBihariBabu.Expence.Tracker.Model.Product;
import com.coderBihariBabu.Expence.Tracker.Service_Layer.ProductService;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class ProductController {

    @Autowired
    private ProductService service;

   

    // ✅ GET ALL
    @GetMapping("/product")
    public List<Product> allProducts() {
        return service.getAll();
    }

    // // // ✅ GET BY ID
    // // @GetMapping("/{id}")
    // // public Product get(@PathVariable Integer id) {
    // //     return service.getById(id);
    // // }
    @GetMapping("/{id}")
    public Product get(@PathVariable Integer id){
        return service.getById(id);
    }

    // ✅ POST
    @PostMapping
    public Product add(@RequestBody Product p) {
        return service.save(p);
    }

    // ✅ DELETE
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }
}
