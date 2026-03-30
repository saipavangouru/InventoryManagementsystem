package com.inventory.dao;

import java.util.List;

import com.inventory.model.Product;

public interface ProductDAO {
    void save(Product p);
    void update(Product p);
    void delete(int id);
    Product getById(int id);
    List<Product> getAll();
    List<Product> search(String keyword);
}