package lk.ijse.service.custom;

import lk.ijse.dto.RentalDto;
import lk.ijse.service.SuperService;
import java.sql.Date;
import java.util.ArrayList;

public interface RentalService extends SuperService {
    boolean createRental(RentalDto rentalDto) throws Exception;
    boolean returnRental(String rentalId, Date returnDate, double lateFee, double damageCharge, String damageDescription, String returnedBy) throws Exception;
    RentalDto searchRental(String id) throws Exception;
    ArrayList<RentalDto> getAllRentals() throws Exception;
    ArrayList<RentalDto> getOverdueRentals() throws Exception;
    ArrayList<RentalDto> getActiveRentals() throws Exception;
    boolean updateOverdueStatus() throws Exception;
}
