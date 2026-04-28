package security.example.spring.security.services;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import security.example.spring.security.DTO.postDto;
import security.example.spring.security.entity.Post;
import security.example.spring.security.exceptions.ResourceNotFoundException;
import security.example.spring.security.repositories.postRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PostServiceImpl implements PostService{

    private final postRepository postRepository;
    ModelMapper modelMapper;


    @Override
    public List<postDto> getAllPosts() {
        return postRepository.findAll().stream().map(postEntity -> modelMapper.map(postEntity, postDto.class)).collect(Collectors.toList());
    }

    @Override
    public postDto createNewPost(postDto inputPost){
        Post post = modelMapper.map(inputPost, Post.class);
        return modelMapper.map(postRepository.save(post), postDto.class);
    }

    @Override
    public postDto getPostById(Long postId){
        Post post = postRepository.findById(postId).orElseThrow(() -> new ResourceNotFoundException("Post with this id " + postId + " not found."));
        return modelMapper.map(post, postDto.class);
    }
}
