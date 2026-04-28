package security.example.spring.security.services;

import security.example.spring.security.DTO.postDto;

import java.util.List;

public interface PostService {

    List<postDto> getAllPosts();

    postDto createNewPost(postDto post);

    postDto getPostById(Long postId);

}
