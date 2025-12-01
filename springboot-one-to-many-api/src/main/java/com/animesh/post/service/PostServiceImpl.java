package com.animesh.post.service;

import com.animesh.post.dto.PostDto;
import com.animesh.post.entity.Post;
import com.animesh.post.exceptions.BadRequestException;
import com.animesh.post.repository.PostRepository;
import com.animesh.user.entity.User;
import com.animesh.user.exceptions.ResourceNotFoundException;
import com.animesh.user.repository.UserRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PostServiceImpl implements PostService{
    private PostRepository postRepository;
    private ModelMapper modelMapper;
    private UserRepository userRepository;
    @Autowired
    public PostServiceImpl(PostRepository postRepository,UserRepository userRepository,ModelMapper modelMapper) {
        this.postRepository = postRepository;
        this.userRepository=userRepository;
        this.modelMapper=modelMapper;
    }

    @Override
    public PostDto addPost(Long userId,PostDto postDto) {
        User user = userRepository.findById(userId).orElseThrow(()->new ResourceNotFoundException("User does not exists with id "+userId));
        Post post = modelMapper.map(postDto, Post.class);
        post.setUser(user);
        Post savedPost = postRepository.save(post);
        PostDto savedPostDto = modelMapper.map(savedPost,PostDto.class);
        savedPostDto.setUserId(savedPost.getUser().getId());

        return savedPostDto;
    }

    @Override
    public PostDto getPostById(Long userId, Long postId) {
        userRepository.findById(userId).orElseThrow(()->new ResourceNotFoundException("User does not exists with id "+userId));
        Post post = postRepository.findById(postId).orElseThrow(()->new ResourceNotFoundException("Post with id "+postId+" does not exists"));
        if(!post.getUser().getId().equals(userId)){
            throw new ResourceNotFoundException("This post does not belongs to this user with id "+userId);
        }
        PostDto postDto=modelMapper.map(post,PostDto.class);
        postDto.setUserId(userId);
        return postDto;
    }

    @Override
    public List<PostDto> getAllPostsByUserId(Long userId) {
        //Retrieving all posts , then matching with userId
     User user = userRepository.findById(userId).orElseThrow(()-> new ResourceNotFoundException("User does not exists wih id "+userId));
     List<PostDto> postDtos=postRepository.findByUserId(userId)
             .stream()
             //findAll().stream()
//             .filter((Post post)->post.getUser().getId().equals(userId))
             .map((Post post)-> modelMapper.map(post, PostDto.class))
             .collect(Collectors.toUnmodifiableList());
     //postDtos.forEach(postDto-> postDto.setUserId(userId));
     return postDtos;
    }

    @Override
    public PostDto updatePost(Long userId, Long postId, PostDto postDto) {
        User user = userRepository.findById(userId)
                .orElseThrow(()->new ResourceNotFoundException("User not found with id "+userId));
        Post post = postRepository.findById(postId)
                .orElseThrow(()->new ResourceNotFoundException("Post does exists with id "+postId));

        if(!post.getUser().getId().equals(userId)){
            throw new BadRequestException("Post with id "+postId + " does not" +
                    "exists for user with id "+userId);
        }

        post.setContent(postDto.getContent());
        post.setDescription(postDto.getDescription());
        post.setTitle(postDto.getTitle());
        Post savedPost = postRepository.save(post);
        PostDto savedPostDto = modelMapper.map(savedPost,PostDto.class);
        //can comment below line , works well
        savedPostDto.setUserId(userId);
        return savedPostDto;
    }

    @Override
    public void deletePost(Long userId, Long postId) {
        userRepository.findById(userId)
                .orElseThrow(()->new ResourceNotFoundException("User does not " +
                        "exists with id "+userId));
        Post post = postRepository.findById(postId)
                .orElseThrow(()->new ResourceNotFoundException("Post does not exists with" +
                        "id "+postId));
        if(!post.getUser().getId().equals(userId)){
            throw new BadRequestException("This post does not belongs to " +
                    "user with id "+userId);
        }
        postRepository.delete(post);
    }
}
