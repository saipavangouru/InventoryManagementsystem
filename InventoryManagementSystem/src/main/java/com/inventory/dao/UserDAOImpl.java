package com.inventory.dao;

import org.springframework.jdbc.core.JdbcTemplate;

import com.inventory.model.User;
import com.inventory.rowmapper.UserRowMapper;

public class UserDAOImpl implements UserDAO {

	private JdbcTemplate jdbcTemplate;

	public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	public User login(String username, String password) {
		try {
			return jdbcTemplate.queryForObject("SELECT * FROM users WHERE username=? AND password=?",
					new UserRowMapper(), username, password);
		} catch (Exception e) {
			return null;
		}
	}

	public void register(User user) {
		jdbcTemplate.update("INSERT INTO users(username,password,role) VALUES(?,?,?)", user.getUsername(),
				user.getPassword(), user.getRole());
	}

	
}