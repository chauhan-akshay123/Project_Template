package security.example.spring.security.controllers;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.*;
import security.example.spring.security.DTO.postDto;
import security.example.spring.security.services.PostService;

import java.util.List;

@RestController
@RequestMapping(path = "/posts")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PostController {

    PostService postService;

    @GetMapping
    public List<postDto> getAllPosts(){
        return postService.getAllPosts();
    }

    @PostMapping
    public postDto createNewPost(@RequestBody postDto inputPost){
        return  postService.createNewPost(inputPost);
    }

    @GetMapping("/{postId}")
    public postDto getPostById(@PathVariable Long postId){
        return postService.getPostById(postId);
    }

}
