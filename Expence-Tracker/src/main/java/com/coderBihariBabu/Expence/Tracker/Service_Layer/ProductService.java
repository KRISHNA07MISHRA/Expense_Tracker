package com.coderBihariBabu.Expence.Tracker.Service_Layer;

import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.coderBihariBabu.Expence.Tracker.Model.Product;
import com.coderBihariBabu.Expence.Tracker.Repository_Layer.ProductRepository;

@Service
public class ProductService {

    private final List<Product> products = new ArrayList<>();

    // Constructor → dummy data load kare
    // public ProductService() {
    //     products.add(new Product(1, "Tea", 10.0, "Office Tea"));
    //     products.add(new Product(2, "Coffee", 25.0, "Cold Coffee"));
    //     products.add(new Product(3, "Burger", 120.0, "Lunch"));
    // }
    @Autowired
    private ProductRepository repo;
    

    public List<Product> getAll(){
        return repo.findAll();
    }

    public Product getById(Integer id){
        return repo.findById(id).orElse(null);
    }
    public Product save(Product p) {
        return repo.save(p);
    }

    public void delete(Integer id) {
        repo.deleteById(id);
    }


    // public List<Product> getAll() {
    //     return products;
    // }

    // // GET by id
    // public Product getById(Integer id) {
    //     return products.stream()
    //                    .filter(p -> p.getId().equals(id))
    //                    .findFirst()
    //                    .orElse(null); // ya throw exception
    // }

    // // POST / add new product
    // public Product save(Product p) {
    //     // auto-increment id
    //     int newId = products.size() + 1;
    //     p.setId(newId);
    //     products.add(p);
    //     return p;
    // }

    // // DELETE
    // public void delete(Integer id) {
    //     products.removeIf(p -> p.getId().equals(id));
    // }
}
