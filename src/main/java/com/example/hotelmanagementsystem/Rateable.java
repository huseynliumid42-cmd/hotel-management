package com.example.hotelmanagementsystem;

public interface Rateable {
    void addReview (int rating,  String comment);
    double getAverageRating();
}
