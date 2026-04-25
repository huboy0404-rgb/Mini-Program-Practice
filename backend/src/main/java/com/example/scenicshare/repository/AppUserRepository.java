package com.example.scenicshare.repository;

import com.example.scenicshare.model.AppUser;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;

@Repository
public class AppUserRepository {
    private final JdbcTemplate jdbcTemplate;

    public AppUserRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public AppUser findById(Long id) {
        String sql = "SELECT id, username, role, created_at FROM app_user WHERE id = ?";
        List<AppUser> list = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(AppUser.class), id);
        return list.isEmpty() ? null : list.get(0);
    }

    public AppUser findByUsername(String username) {
        String sql = "SELECT id, username, role, created_at FROM app_user WHERE username = ?";
        List<AppUser> list = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(AppUser.class), username);
        return list.isEmpty() ? null : list.get(0);
    }

    public AppUser save(String username, String role) {
        String sql = "INSERT INTO app_user (username, role) VALUES (?, ?)";
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcTemplate.update(conn -> {
            PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, username);
            ps.setString(2, role);
            return ps;
        }, keyHolder);

        Number key = keyHolder.getKey();
        if (key == null) {
            return null;
        }
        return findById(key.longValue());
    }
}
