package com.example.scenicshare.service;

import com.example.scenicshare.model.CreatePostRequest;
import com.example.scenicshare.model.ScenicPost;
import com.example.scenicshare.repository.ScenicPostRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ScenicPostService {
    private final ScenicPostRepository scenicPostRepository;

    public ScenicPostService(ScenicPostRepository scenicPostRepository) {
        this.scenicPostRepository = scenicPostRepository;
    }

    public List<ScenicPost> listPosts() {
        return scenicPostRepository.findAllOrderByNewest();
    }

    public ScenicPost createPost(CreatePostRequest request, Long userId, String authorName) {
        ScenicPost post = new ScenicPost();
        post.setUserId(userId);
        post.setTitle(request.getTitle().trim());
        post.setDescription(request.getDescription().trim());
        post.setImageUrl(request.getImageUrl().trim());
        post.setAuthorName(authorName);
        return scenicPostRepository.save(post);
    }

    public void deletePost(Long id) {
        int affectedRows = scenicPostRepository.deleteById(id);
        if (affectedRows == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "内容不存在");
        }
    }
}
