package com.example.hotelmanagementsystem;

public class Review {
    private int rating;  // 1-5
    private String comment;

    public Review (int rating, String comment) {
        setRating(rating);
        setComment(comment);
    }
    public int getRating() {
        return rating;
    }
    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment == null ? "" : comment;
    }

    public void setRating(int rating) {
        if (rating < 1)
            rating = 1;
        if (rating >5)
            rating = 5;
        this.rating = rating;
    }

    @Override
    public String toString() {
        return String.format("Rating: %d | Comment : %s", rating, comment);
    }
}
