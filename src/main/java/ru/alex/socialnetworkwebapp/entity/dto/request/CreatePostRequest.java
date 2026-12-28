package ru.alex.socialnetworkwebapp.entity.dto.request;


public record CreatePostRequest(String author, String title) {
    @Override
    public String author() {
        return author;
    }

    @Override
    public String title() {
        return title;
    }
}
