package ru.alex.socialnetworkwebapp.entity.dto.request;



public record UpdatePostRequest(String author, String title,int numberOfLikes, int numberOfDislikes) {
    @Override
    public String author() {
        return author;
    }

    @Override
    public String title() {
        return title;
    }

    @Override
    public int numberOfLikes() {
        return numberOfLikes;
    }

    @Override
    public int numberOfDislikes() {
        return numberOfDislikes;
    }
}
