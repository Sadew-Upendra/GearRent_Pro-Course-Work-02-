package lk.ijse.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;

public class AdminViewController {

    @FXML
    private AnchorPane contentPane;

    @FXML
    private Label branch;

    @FXML
    private Label category;

    @FXML
    private Label customer;

    @FXML
    private Label dashboard;

    @FXML
    private Label equipment;

    @FXML
    private Label overdueRental;

    @FXML
    private Label raservation;

    @FXML
    private Label rental;

    @FXML
    private Label report;

    @FXML
    void branchOnClick(MouseEvent event) {
        loadUI("branch.fxml");
    }

    @FXML
    void categoryOnClick(MouseEvent event) {
        loadUI("category.fxml");
    }

    @FXML
    void customerOnClick(MouseEvent event) {
        loadUI("customer.fxml");
    }

    @FXML
    void dashboardOnClick(MouseEvent event) {
        loadUI("dashboard.fxml");
    }
    
    @FXML
    public void initialize() {
        // Load dashboard by default
        dashboardOnClick(null);
    }

    @FXML
    void equipmentOnClick(MouseEvent event) {
        loadUI("equipment.fxml");
    }

    @FXML
    void overdue_rentalOnClick(MouseEvent event) {
        loadUI("overdueRental.fxml");
    }

    @FXML
    void rentalOnClick(MouseEvent event) {
        loadUI("rental.fxml");
    }

    @FXML
    void reportOnClick(MouseEvent event) {
        loadUI("reports.fxml");
    }

    @FXML
    void reservationOnClick(MouseEvent event) {
        loadUI("reservation.fxml");
    }

    private void loadUI(String fxml) {
        try {
            Parent root = FXMLLoader.load(
                    getClass().getResource("/lk/ijse/" + fxml));

            contentPane.getChildren().clear();
            contentPane.getChildren().add(root);

            AnchorPane.setTopAnchor(root, 0.0);
            AnchorPane.setBottomAnchor(root, 0.0);
            AnchorPane.setLeftAnchor(root, 0.0);
            AnchorPane.setRightAnchor(root, 0.0);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
