package com.example.blogapi.demoblogapi.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.blogapi.demoblogapi.Dto.Postdto;
import com.example.blogapi.demoblogapi.model.Post;
import com.example.blogapi.demoblogapi.model.User;
import com.example.blogapi.demoblogapi.repository.Postrepo;
import com.example.blogapi.demoblogapi.repository.Userrepo;

@Service
public class PostService {
    private final Postrepo postrepo;
    private final Userrepo userrepo;

    public PostService(Postrepo postrepo,Userrepo userrepo)
    {
        this.postrepo=postrepo;
        this.userrepo=userrepo;
    }

    public Postdto Addpost(Postdto post)
    {
        User findUser=userrepo.findById(post.getUserid()).orElseThrow(()-> new RuntimeException("the searched user is not found"));
        Post createpost=Post.builder().title(post.getTitle()).content(post.getContent()).user(findUser).build();
        Post saved =postrepo.save(createpost);
        return MaketoDto(saved);
    }
    public List<Postdto> findallpost()
    {
        return postrepo.findAll().stream().map(this::MaketoDto).collect(Collectors.toList());
    }
    public List<Postdto> findallpost(Long userpostId)
    {
        return postrepo.findByUserId(userpostId).stream().map(this::MaketoDto).collect(Collectors.toList());
    }
    public void deletepost(Long id){
        postrepo.deleteById(id);
    }
    public Postdto updatePostdto(Post post,Long id)
    {
        Post findpost=postrepo.findById(id).orElseThrow(()-> new RuntimeException("the searched post is not found"));
        findpost.setTitle(post.getTitle());
        findpost.setContent(post.getContent());
        Post update=postrepo.save(findpost);
        return MaketoDto(update);
    }
    private Postdto MaketoDto(Post saved)
    {
        return Postdto.builder().id(saved.getId()).title(saved.getTitle()).content(saved.getContent())
            .userName(saved.getUser() != null ? saved.getUser().getName() : null) .build();
    }
}
