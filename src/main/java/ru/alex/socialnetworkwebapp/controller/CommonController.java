package ru.alex.socialnetworkwebapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import ru.alex.socialnetworkwebapp.client.PostClient;
import ru.alex.socialnetworkwebapp.entity.dto.PostDto;
import ru.alex.socialnetworkwebapp.entity.dto.PostsContainerDto;
import ru.alex.socialnetworkwebapp.entity.dto.request.CreatePostRequest;
import ru.alex.socialnetworkwebapp.entity.dto.request.UpdatePostRequest;

@Controller
public class CommonController {


    private final PostClient postClient;
    private final RestTemplate restTemplate;

    @Autowired
    public CommonController(PostClient postClient, RestTemplate restTemplate) {
        this.postClient = postClient;
        this.restTemplate = restTemplate;
    }

    @GetMapping("/")
    public String redirectToMainPage() {
        return "redirect:/posts";
    }

    @GetMapping("/posts")
    public String getMainPage(Model model) {
        PostsContainerDto posts = postClient.findAll();
        model.addAttribute("posts",posts.getPosts());
        return "main-page";
    }

    @GetMapping("/posts/{id}")
    public String getPostDetailsPage(@PathVariable int id,Model model) {
        PostDto post = postClient.findById(id);
        model.addAttribute("post",post);
        return "details-page";
    }

    @PostMapping("/posts/{id}/delete")
    public String deletePost(@PathVariable int id){
        postClient.deleteById(id);
        return "redirect:/posts";
    }

    @PostMapping("/posts/create")
    public String createPost(@RequestParam String author,
                             @RequestParam String title){
        CreatePostRequest request = new CreatePostRequest(author,title);
        postClient.save(request);

        return "redirect:/posts";
    }

    @PostMapping("/posts/{id}/update")
    public String updatePost(@PathVariable int id,
                             @RequestParam String author,
                             @RequestParam String title,
                             @RequestParam int numberOfLikes,
                             @RequestParam int numberOfDislikes
                             ){
        UpdatePostRequest updatePostRequest = new UpdatePostRequest(author,title,numberOfLikes, numberOfDislikes);
        postClient.updateById(id,updatePostRequest);

        return "redirect:/posts/"+id;
    }

}
