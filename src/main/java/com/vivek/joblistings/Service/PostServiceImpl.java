package com.vivek.joblistings.Service;

import com.vivek.joblistings.Model.Post;
import com.vivek.joblistings.Repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@RequiredArgsConstructor
@Service
public class PostServiceImpl implements PostService{

    @Autowired
    PostRepository postRepository;

    @Override
    public List<Post> getAllJobPostings() {
        return postRepository.findAll();
    }

    @Override
    public void createJobPost(Post post) {
        postRepository.save(post);
    }
}
