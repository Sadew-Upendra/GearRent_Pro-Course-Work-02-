package lk.ijse.service.custom;

import lk.ijse.dto.ReservationDto;
import lk.ijse.service.SuperService;
import java.util.ArrayList;

public interface ReservationService extends SuperService {
    boolean createReservation(ReservationDto reservationDto) throws Exception;
    boolean cancelReservation(String reservationId) throws Exception;
    boolean convertReservationToRental(String reservationId, String rentalId) throws Exception;
    ReservationDto searchReservation(String id) throws Exception;
    ArrayList<ReservationDto> getAllReservations() throws Exception;
    ArrayList<ReservationDto> getActiveReservations() throws Exception;
}
