package com.example.scenicshare.service;

import com.example.scenicshare.model.AppUser;
import com.example.scenicshare.model.SimLoginRequest;
import com.example.scenicshare.repository.AppUserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AuthService {
    private final AppUserRepository appUserRepository;

    public AuthService(AppUserRepository appUserRepository) {
        this.appUserRepository = appUserRepository;
    }

    public AppUser simLogin(SimLoginRequest request) {
        String username = request.getUsername().trim();
        String role = normalizeRole(request.getRole());

        AppUser user = appUserRepository.findByUsername(username);
        if (user != null) {
            if (!role.equals(user.getRole())) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "用户名已存在，请换一个用户名");
            }
            return user;
        }
        return appUserRepository.save(username, role);
    }

    public AppUser requireUser(Long userId) {
        if (userId == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "请先登录");
        }
        AppUser user = appUserRepository.findById(userId);
        if (user == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "登录信息已失效");
        }
        return user;
    }

    private String normalizeRole(String role) {
        String value = role == null ? "" : role.trim().toLowerCase();
        if (!"user".equals(value) && !"admin".equals(value)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "角色必须是 user 或 admin");
        }
        return value;
    }
}
