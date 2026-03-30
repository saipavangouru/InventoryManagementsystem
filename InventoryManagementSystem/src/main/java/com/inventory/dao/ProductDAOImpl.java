package com.inventory.dao;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;

import com.inventory.model.Product;
import com.inventory.rowmapper.ProductRowMapper;

public class ProductDAOImpl implements ProductDAO {

    private JdbcTemplate jdbcTemplate;

    public void setJdbcTemplate(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }

    public void save(Product p){
        jdbcTemplate.update("INSERT INTO product(name,quantity,price) VALUES(?,?,?)",
                p.getName(), p.getQuantity(), p.getPrice());
    }

    public void update(Product p){
        jdbcTemplate.update("UPDATE product SET name=?,quantity=?,price=? WHERE id=?",
                p.getName(), p.getQuantity(), p.getPrice(), p.getId());
    }

    public void delete(int id){
        jdbcTemplate.update("DELETE FROM product WHERE id=?", id);
    }

    public Product getById(int id){
        return jdbcTemplate.queryForObject("SELECT * FROM product WHERE id=?",
                new ProductRowMapper(), id);
    }

    public List<Product> getAll(){
        return jdbcTemplate.query("SELECT * FROM product", new ProductRowMapper());
    }

    public List<Product> search(String keyword){
        return jdbcTemplate.query("SELECT * FROM product WHERE name LIKE ?",
                new ProductRowMapper(), "%" + keyword + "%");
    }
}