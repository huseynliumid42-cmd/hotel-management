package com.example.hotelmanagementsystem;

public class LuxuryHotel extends Hotel{

    private boolean  hasPool;

    public LuxuryHotel(String hotelName, String location, boolean hasPool) {

        super(hotelName, location);
        this.hasPool = hasPool;
    }

    public boolean hasPool() {
        return hasPool;
    }




    @Override
    public void displayDetails() {
        System.out.println("\n   LUXURY HOTEl  ");
        printBasicInfo();
        System.out.println("Has pool:" + (hasPool ? "Yes" : "No"));
        System.out.printf("Average Rating: %.2f / 5.0\n", getAverageRating());




        if (getReviewCount()> 0) {
            System.out.println("Reviews");
            for (Review r : getReviews()) {
                System.out.println(" -" + r);
            }
        }
        System.out.println();
    }
}
