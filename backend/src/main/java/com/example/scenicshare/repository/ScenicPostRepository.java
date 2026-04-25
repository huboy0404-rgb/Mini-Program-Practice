package com.example.scenicshare.repository;

import com.example.scenicshare.model.ScenicPost;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;

@Repository
public class ScenicPostRepository {
    private final JdbcTemplate jdbcTemplate;

    public ScenicPostRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<ScenicPost> findAllOrderByNewest() {
        String sql = "SELECT id, user_id, title, description, image_url, author_name, created_at FROM scenic_post ORDER BY id DESC";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(ScenicPost.class));
    }

    public ScenicPost save(ScenicPost post) {
        String sql = "INSERT INTO scenic_post (user_id, title, description, image_url, author_name) VALUES (?, ?, ?, ?, ?)";
        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(conn -> {
            PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setLong(1, post.getUserId());
            ps.setString(2, post.getTitle());
            ps.setString(3, post.getDescription());
            ps.setString(4, post.getImageUrl());
            ps.setString(5, post.getAuthorName());
            return ps;
        }, keyHolder);

        Number key = keyHolder.getKey();
        if (key != null) {
            post.setId(key.longValue());
        }
        return post;
    }

    public int deleteById(Long id) {
        String sql = "DELETE FROM scenic_post WHERE id = ?";
        return jdbcTemplate.update(sql, id);
    }
}
