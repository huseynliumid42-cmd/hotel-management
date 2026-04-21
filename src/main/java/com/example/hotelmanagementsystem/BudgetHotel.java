package com.example.hotelmanagementsystem;

public class BudgetHotel extends Hotel{
    private double dailyFee;

    public BudgetHotel(String hotelname, String location, double dailyFee) {
        super(hotelname, location);
        this.dailyFee = dailyFee;
    }

    public double getDailyFee() {
        return dailyFee;
    }



    @Override
    public void displayDetails() {
        System.out.println("\n  BUDGET HOTEL");
        printBasicInfo();
        System.out.printf("Daily Fee: %.2f AZN\n", dailyFee);
        System.out.printf("Avarage Rating: %.2f / 5.0\n", getAverageRating());





        if (getReviewCount() > 0) {
            System.out.println("Reviews");
            for (Review r: getReviews()) {
                System.out.println("  - " + r);
            }
        }
        System.out.println();
    }
}
