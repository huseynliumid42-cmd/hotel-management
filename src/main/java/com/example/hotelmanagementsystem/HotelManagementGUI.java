package com.example.hotelmanagementsystem;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class HotelManagementGUI extends Application {

    private final ObservableList<Hotel> hotels = FXCollections.observableArrayList();

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        
        hotels.add(new LuxuryHotel("Grand Palace", "Baku", true));
        hotels.add(new LuxuryHotel("Sea View Resort", "Baku", true));
        hotels.add(new BudgetHotel("City Budget Inn", "Nakhcivan", 35.0));
        hotels.add(new BudgetHotel("Travel's Stop", "Ganja", 25.0));

        primaryStage.setTitle("Hotel Management System");

        BorderPane root = new BorderPane();
        root.setPadding(new Insets(10));

        
        Text listTitle = new Text("Available Hotels");
        listTitle.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        
        ListView<Hotel> hotelListView = new ListView<>(hotels);
        hotelListView.setPrefWidth(300);
        hotelListView.setCellFactory(param -> new ListCell<>() {
            @Override
            protected void updateItem(Hotel item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null || item.getHotelName() == null) {
                    setText(null);
                } else {
                    setText(item.getHotelName() + " (" + item.getLocation() + ")");
                }
            }
        });
        
        VBox leftBox = new VBox(10, listTitle, hotelListView);
        leftBox.setPadding(new Insets(0, 10, 0, 0));
        root.setLeft(leftBox);

        
        VBox detailsView = new VBox(10);
        detailsView.setPadding(new Insets(10));
        root.setCenter(detailsView);
        
        
        Label placeholder = new Label("Select a hotel to see details.");
        placeholder.setFont(Font.font("Arial", 20));
        detailsView.getChildren().add(placeholder);


        
        hotelListView.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                updateDetailsView(detailsView, newSelection);
            } else {
                detailsView.getChildren().clear();
                detailsView.getChildren().add(placeholder);
            }
        });

        Scene scene = new Scene(root, 900, 600);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void updateDetailsView(VBox detailsView, Hotel hotel) {
        detailsView.getChildren().clear();

        
        Text hotelTitle = new Text(hotel.getHotelName());
        hotelTitle.setFont(Font.font("Arial", FontWeight.BOLD, 24));

        
        Text basicInfo = new Text(String.format("Location: %s\nAverage Rating: %.2f / 5.0 (%d reviews)",
                hotel.getLocation(), hotel.getAverageRating(), hotel.getReviewCount()));
        basicInfo.setFont(Font.font("Arial", 14));

        VBox hotelInfoBox = new VBox(5, hotelTitle, basicInfo);
        hotelInfoBox.setPadding(new Insets(0, 0, 10, 0));

        
        if (hotel instanceof LuxuryHotel) {
            LuxuryHotel lh = (LuxuryHotel) hotel;
            hotelInfoBox.getChildren().add(new Text("Type: Luxury Hotel"));
            hotelInfoBox.getChildren().add(new Text("Has Pool: " + (lh.hasPool() ? "Yes" : "No")));
        } else if (hotel instanceof BudgetHotel) {
            BudgetHotel bh = (BudgetHotel) hotel;
            hotelInfoBox.getChildren().add(new Text("Type: Budget Hotel"));
            hotelInfoBox.getChildren().add(new Text(String.format("Daily Fee: %.2f AZN", bh.getDailyFee())));
        }

        
        Button addReviewButton = new Button("Add Review");
        addReviewButton.setOnAction(e -> showAddReviewDialog(hotel, () -> {
            
            updateDetailsView(detailsView, hotel);
            
            int selectedIndex = hotels.indexOf(hotel);
            hotels.set(selectedIndex, hotel);
        }));
        
        if (hotel.getReviewCount() >= Hotel.MAX_REVIEWS) {
            addReviewButton.setDisable(true);
            addReviewButton.setText("Review Limit Reached");
        }

        HBox buttonBar = new HBox(addReviewButton);
        buttonBar.setPadding(new Insets(10, 0, 10, 0));

        
        Label reviewsTitle = new Label("Reviews");
        reviewsTitle.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        ListView<Review> reviewListView = new ListView<>();
        if (hotel.getReviewCount() > 0) {
            reviewListView.getItems().setAll(hotel.getReviews());
        } else {
            reviewListView.setPlaceholder(new Label("No reviews yet."));
        }
        reviewListView.setPrefHeight(250);

        detailsView.getChildren().addAll(hotelInfoBox, buttonBar, new Separator(), reviewsTitle, reviewListView);
    }

    private void showAddReviewDialog(Hotel hotel, Runnable onReviewAdded) {
        Stage dialog = new Stage();
        dialog.initModality(Modality.APPLICATION_MODAL);
        dialog.setTitle("Add Review for " + hotel.getHotelName());

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 20, 10, 10));

        
        Label ratingLabel = new Label("Rating (1-5):");
        ComboBox<Integer> ratingComboBox = new ComboBox<>(FXCollections.observableArrayList(1, 2, 3, 4, 5));
        ratingComboBox.setValue(5);

        
        Label commentLabel = new Label("Comment:");
        TextArea commentArea = new TextArea();
        commentArea.setWrapText(true);
        commentArea.setPromptText("Write your review here...");

        grid.add(ratingLabel, 0, 0);
        grid.add(ratingComboBox, 1, 0);
        grid.add(commentLabel, 0, 1);
        grid.add(commentArea, 1, 1, 2, 1); 

        
        Button submitButton = new Button("Submit");
        submitButton.setDefaultButton(true);
        submitButton.setOnAction(e -> {
            Integer rating = ratingComboBox.getValue();
            String comment = commentArea.getText();
            if (rating != null && comment != null && !comment.trim().isEmpty()) {
                hotel.addReview(rating, comment.trim());
                onReviewAdded.run(); 
                dialog.close();
            } else {
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("Missing Information");
                alert.setHeaderText(null);
                alert.setContentText("Please select a rating and write a comment.");
                alert.showAndWait();
            }
        });

        HBox buttonBox = new HBox(submitButton);
        buttonBox.setAlignment(Pos.CENTER_RIGHT);
        grid.add(buttonBox, 1, 2, 2, 1);

        Scene dialogScene = new Scene(grid);
        dialog.setScene(dialogScene);
        dialog.showAndWait();
    }
}
