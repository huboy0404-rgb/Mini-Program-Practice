package com.example.scenicshare.controller;

import com.example.scenicshare.model.CreatePostRequest;
import com.example.scenicshare.model.ScenicPost;
import com.example.scenicshare.model.AppUser;
import com.example.scenicshare.service.AuthService;
import com.example.scenicshare.service.ScenicPostService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;
import java.util.List;

@RestController
@RequestMapping("/api/posts")
public class ScenicPostController {
    private final ScenicPostService scenicPostService;
    private final AuthService authService;

    public ScenicPostController(ScenicPostService scenicPostService, AuthService authService) {
        this.scenicPostService = scenicPostService;
        this.authService = authService;
    }

    @GetMapping
    public List<ScenicPost> list() {
        return scenicPostService.listPosts();
    }

    @PostMapping
    public ScenicPost create(
            @Valid @RequestBody CreatePostRequest request,
            @RequestHeader(value = "X-User-Id", required = false) Long userId
    ) {
        AppUser user = authService.requireUser(userId);
        return scenicPostService.createPost(request, user.getId(), user.getUsername());
    }

    @DeleteMapping("/{id}")
    public Map<String, String> delete(
            @PathVariable Long id,
            @RequestHeader(value = "X-User-Id", required = false) Long userId
    ) {
        AppUser user = authService.requireUser(userId);
        if (!"admin".equals(user.getRole())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "仅管理员可删除");
        }
        scenicPostService.deletePost(id);
        return Map.of("message", "删除成功");
    }
}
