package com.example.hotelmanagementsystem;

public abstract class Hotel implements Rateable {


    private String hotelName;
    private String location;

    protected Review[] reviews;
    protected int reviewCount;
    public static final int MAX_REVIEWS = 20;


    public Hotel (String hotelName, String location) {
        this.hotelName = hotelName;
        this.location = location;
        this.reviews = new Review[MAX_REVIEWS];
        this.reviewCount = 0;
    }



    public String getHotelName() {
        return hotelName;
    }

    public String getLocation() {
        return location;
    }

    public int getReviewCount () {
        return  reviewCount;
    }



    public Review[] getReviews() {
        Review [] copy = new Review[reviewCount];
        System.arraycopy(reviews, 0, copy, 0, reviewCount);
        return copy;
    }

    public abstract void displayDetails();



    @Override
    public void addReview(int rating, String comment) {
        if (reviewCount < reviews.length) {
            reviews [reviewCount++] = new Review(rating, comment);
        }

    }

    @Override
    public double getAverageRating() {
        if (reviewCount == 0) return 0.0;
        double total = 0.0;
        for (int i = 0; i<reviewCount; i++){
            total += reviews[i].getRating();
        }
        return total / reviewCount;
    }


    protected void printBasicInfo () {
        System.out.printf("Name: %s | Location : %s | Rewievs: %d\n",
        hotelName, location, reviewCount);
    }
}

