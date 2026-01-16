package com.coderBihariBabu.Expence.Tracker.Repository_Layer;

import org.springframework.data.jpa.repository.JpaRepository;

import com.coderBihariBabu.Expence.Tracker.Model.Product;

public interface ProductRepository extends JpaRepository<Product,Integer> {

}
