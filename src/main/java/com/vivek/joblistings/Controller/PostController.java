package com.vivek.joblistings.Controller;

import com.vivek.joblistings.Model.Post;
import com.vivek.joblistings.Service.PostService;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@RestController
@RequiredArgsConstructor
public class PostController {

    @Autowired
    PostService postService;

    @RequestMapping(value="/")
    public void redirect(HttpServletResponse response) throws IOException {
        response.sendRedirect("/swagger-ui.html");
    }

    @GetMapping("/posts")
    public ResponseEntity<?> getAllPosts()
    {
        List<Post> jobPosts = postService.getAllJobPostings();
        return new ResponseEntity<>(jobPosts,HttpStatus.OK);
    }

    @PostMapping("/posts")
    public ResponseEntity<?> createJobPost(@RequestBody Post post)
    {
        postService.createJobPost(post);
        return new ResponseEntity<>("Created",HttpStatus.CREATED);
    }


}
