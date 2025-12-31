package lk.ijse.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import lk.ijse.dto.ReservationDto;
import lk.ijse.service.ServiceFactory;
import lk.ijse.service.custom.ReservationService;

import java.util.ArrayList;

public class ReservationController {
    private ReservationService reservationService = (ReservationService) ServiceFactory.getInstance()
            .getService(ServiceFactory.ServiceType.RESERVATION);

    @FXML
    private TableColumn<ReservationDto, String> branch;

    @FXML
    private TableColumn<ReservationDto, String> equipmentCode;

    @FXML
    private Button btnCancel;

    @FXML
    private Button btnConvert;

    @FXML
    private Button btnCreate;

    @FXML
    private Button btnRefresh;

    @FXML
    private TableColumn<ReservationDto, String> customerName;

    @FXML
    private TableColumn<ReservationDto, String> id;

    @FXML
    private TableColumn<ReservationDto, java.sql.Date> startDate;

    @FXML
    private TableColumn<ReservationDto, java.sql.Date> endDate;

    @FXML
    private TableColumn<ReservationDto, String> status;

    @FXML
    private TableView<ReservationDto> tblReservation;

    @FXML
    void cancelOnAction(ActionEvent event) {
        ReservationDto selected = tblReservation.getSelectionModel().getSelectedItem();
        if (selected == null) {
            new Alert(Alert.AlertType.WARNING, "Please select a reservation to cancel!").show();
            return;
        }
        try {
            reservationService.cancelReservation(selected.getReservationId());
            new Alert(Alert.AlertType.INFORMATION, "Reservation cancelled successfully!").show();
            refreshOnAction(event);
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, "Error: " + e.getMessage()).show();
            e.printStackTrace();
        }
    }

    @FXML
    void convertOnAction(ActionEvent event) {
        ReservationDto selected = tblReservation.getSelectionModel().getSelectedItem();
        if (selected == null || !"Active".equals(selected.getStatus())) {
            new Alert(Alert.AlertType.WARNING, "Please select an active reservation to convert!").show();
            return;
        }
        // Navigate to rental creation form with reservation details
        new Alert(Alert.AlertType.INFORMATION, "Convert to Rental feature - Navigate to Rental form").show();
    }

    @FXML
    void createOnAction(ActionEvent event) {
        navigateToReservationDetailsForm();
    }

    private void navigateToReservationDetailsForm() {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/lk/ijse/reservationDetails.fxml"));
        try {
            Parent parent = loader.load();
            Scene scene = new Scene(parent);
            Stage stage = new Stage();
            stage.setScene(scene);
            stage.setTitle("New Reservation");
            stage.showAndWait();
            initialize();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void refreshOnAction(ActionEvent event) {
        loadReservations();
    }

    @FXML
    void tableClickOnAction(MouseEvent event) {
    }

    @FXML
    public void initialize() {
        // Add null checks to prevent NullPointerException
        if (id != null) {
            id.setCellValueFactory(new PropertyValueFactory<>("reservationId"));
        }
        if (equipmentCode != null) {
            equipmentCode.setCellValueFactory(new PropertyValueFactory<>("equipmentCode"));
        }
        if (customerName != null) {
            customerName.setCellValueFactory(new PropertyValueFactory<>("customerName"));
        }
        if (branch != null) {
            branch.setCellValueFactory(new PropertyValueFactory<>("branchName"));
        }
        if (startDate != null) {
            startDate.setCellValueFactory(new PropertyValueFactory<>("startDate"));
        }
        if (endDate != null) {
            endDate.setCellValueFactory(new PropertyValueFactory<>("endDate"));
        }
        if (status != null) {
            status.setCellValueFactory(new PropertyValueFactory<>("status"));
        }

        if (tblReservation != null) {
            loadReservations();
        }
    }

    private void loadReservations() {
        try {
            ObservableList<ReservationDto> reservationList = FXCollections.observableArrayList();
            ArrayList<ReservationDto> allReservations = reservationService.getAllReservations();
            reservationList.addAll(allReservations);
            tblReservation.setItems(reservationList);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
