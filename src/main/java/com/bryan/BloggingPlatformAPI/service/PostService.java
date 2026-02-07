package com.bryan.BloggingPlatformAPI.service;

import com.bryan.BloggingPlatformAPI.exception.BadRequestException;
import com.bryan.BloggingPlatformAPI.exception.PostNotFoundException;
import com.bryan.BloggingPlatformAPI.model.Post;
import com.bryan.BloggingPlatformAPI.model.dto.RequestPostDto;
import com.bryan.BloggingPlatformAPI.model.dto.UpdatePostDto;
import com.bryan.BloggingPlatformAPI.repository.PostRepo;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class PostService {

    private final PostRepo repo;

    public  PostService(PostRepo repo){
        this.repo = repo;
    }

    public Post addPost(RequestPostDto postDto){
        Post post = new Post(postDto.title(), postDto.content(), postDto.category(), postDto.tags());
        int id = repo.add(post);

        return repo.getPostById(id).orElseThrow(() -> new PostNotFoundException(id));
    }

    public Post updatePost(UpdatePostDto postDto, int id) {
        Post post = repo.getPostById(id).orElseThrow(() -> new PostNotFoundException(id));

        post.setUpdatedAt(LocalDate.now());

        if(postDto.title() != null){
            post.setTitle(postDto.title());
        }
        if(postDto.tags() != null){
            post.setTags(postDto.tags());
        }
        if(postDto.content() != null){
            post.setContent(postDto.content());
        }
        if(postDto.category() != null){
            post.setCategory(postDto.category());
        }
        repo.update(post);
        return repo.getPostById(id).orElseThrow();
    }

    public void deletePost(int id) {
        Post post = repo.getPostById(id).orElseThrow(() -> new PostNotFoundException(id));
        repo.deleteById(post);
    }

    public Post getPostById(int id) {
        return repo.getPostById(id).orElseThrow(() -> new PostNotFoundException(id));
    }

    public List<Post> getAllPosts(){
        return repo.getAll();
    }

    public List<Post> getPostsByTerm(String term) {
        if(term.length() > 20){
            throw new BadRequestException("Search term too long");
        }
        String likeTerm = '%' + term + '%';
        return repo.findAllByTerm(likeTerm);
    }
}
