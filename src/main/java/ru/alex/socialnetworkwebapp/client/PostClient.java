package ru.alex.socialnetworkwebapp.client;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import ru.alex.socialnetworkwebapp.entity.dto.PostDto;
import ru.alex.socialnetworkwebapp.entity.dto.PostsContainerDto;
import ru.alex.socialnetworkwebapp.entity.dto.request.CreatePostRequest;
import ru.alex.socialnetworkwebapp.entity.dto.request.UpdatePostRequest;

@Component
public class PostClient {
    private final RestTemplate restTemplate;

    @Value("${post.client.base-url}")
    private String baseUrl;

    @Autowired
    public PostClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public PostsContainerDto findAll(){
        System.out.println("BASE URL = [" + baseUrl + "]");
        return restTemplate.getForObject(baseUrl, PostsContainerDto.class);
    }

    public PostDto findById(int id){
        return restTemplate.getForObject(baseUrl +"/"+id, PostDto.class);
    }

    public PostDto save(CreatePostRequest request){
        return restTemplate.postForObject(baseUrl,request, PostDto.class);

    }

    public void updateById(int id,UpdatePostRequest request){
        restTemplate.put(baseUrl+"/"+id,request);

    }
    public void deleteById(int id){
        restTemplate.delete(baseUrl+"/"+id);
    }
}
