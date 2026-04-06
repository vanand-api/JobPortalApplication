package com.vivek.joblistings.Service;

import com.vivek.joblistings.Model.Post;

import java.util.List;

public interface PostService {
    List<Post> getAllJobPostings();

    void createJobPost(Post post);
}
