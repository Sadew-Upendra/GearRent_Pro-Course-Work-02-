package lk.ijse.dao.custom.impl;

import java.sql.*;
import java.util.ArrayList;
import lk.ijse.dao.CrudUtil;
import lk.ijse.dao.custom.RentalDao;
import lk.ijse.entity.RentalEntity;

public class RentalDaoImpl implements RentalDao {
    
    @Override
    public boolean save(RentalEntity entity) throws Exception {
        return CrudUtil.executeUpdate(
            "INSERT INTO Rental (rental_id, equipment_id, customer_id, branch_id, reservation_id, " +
            "start_date, end_date, rental_amount, security_deposit, membership_discount, " +
            "long_rental_discount, final_amount, payment_status, rental_status, created_by) " +
            "VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)",
            entity.getRentalId(),
            entity.getEquipmentId(),
            entity.getCustomerId(),
            entity.getBranchId(),
            entity.getReservationId(),
            entity.getStartDate(),
            entity.getEndDate(),
            entity.getRentalAmount(),
            entity.getSecurityDeposit(),
            entity.getMembershipDiscount(),
            entity.getLongRentalDiscount(),
            entity.getFinalAmount(),
            entity.getPaymentStatus(),
            entity.getRentalStatus(),
            entity.getCreatedBy()
        );
    }

    @Override
    public boolean update(RentalEntity entity) throws Exception {
        return CrudUtil.executeUpdate(
            "UPDATE Rental SET actual_return_date=?, rental_status=?, late_fee=?, " +
            "damage_charge=?, damage_description=?, total_charges=?, refund_amount=?, " +
            "additional_payment=?, returned_by=? WHERE rental_id=?",
            entity.getActualReturnDate(),
            entity.getRentalStatus(),
            entity.getLateFee(),
            entity.getDamageCharge(),
            entity.getDamageDescription(),
            entity.getTotalCharges(),
            entity.getRefundAmount(),
            entity.getAdditionalPayment(),
            entity.getReturnedBy(),
            entity.getRentalId()
        );
    }

    @Override
    public boolean delete(String id) throws Exception {
        return CrudUtil.executeUpdate(
            "UPDATE Rental SET rental_status='Cancelled' WHERE rental_id=?", id
        );
    }

    @Override
    public RentalEntity search(String id) throws Exception {
        ResultSet rs = CrudUtil.executeQuery("SELECT * FROM Rental WHERE rental_id=?", id);
        if (rs.next()) {
            return extractRentalFromResultSet(rs);
        }
        return null;
    }

    @Override
    public ArrayList<RentalEntity> getAll() throws Exception {
        ResultSet rs = CrudUtil.executeQuery("SELECT * FROM Rental ORDER BY rental_id ASC");
        ArrayList<RentalEntity> list = new ArrayList<>();
        while (rs.next()) {
            list.add(extractRentalFromResultSet(rs));
        }
        return list;
    }

    @Override
    public ArrayList<RentalEntity> getOverdueRentals() throws Exception {
        String sql = "SELECT * FROM Rental WHERE rental_status IN ('Active', 'Overdue') " +
                     "AND actual_return_date IS NULL AND end_date < CURDATE() ORDER BY rental_id ASC";
        ResultSet rs = CrudUtil.executeQuery(sql);
        ArrayList<RentalEntity> list = new ArrayList<>();
        while (rs.next()) {
            list.add(extractRentalFromResultSet(rs));
        }
        return list;
    }

    @Override
    public ArrayList<RentalEntity> getActiveRentals() throws Exception {
        ResultSet rs = CrudUtil.executeQuery(
            "SELECT * FROM Rental WHERE rental_status='Active' ORDER BY start_date DESC"
        );
        ArrayList<RentalEntity> list = new ArrayList<>();
        while (rs.next()) {
            list.add(extractRentalFromResultSet(rs));
        }
        return list;
    }

    @Override
    public boolean updateOverdueStatus() throws Exception {
        return CrudUtil.executeUpdate(
            "UPDATE Rental SET rental_status='Overdue' WHERE rental_status='Active' AND end_date < CURDATE()"
        );
    }

    private RentalEntity extractRentalFromResultSet(ResultSet rs) throws SQLException {
        return new RentalEntity(
            rs.getString("rental_id"),
            rs.getString("equipment_id"),
            rs.getString("customer_id"),
            rs.getString("branch_id"),
            rs.getString("reservation_id"),
            rs.getDate("start_date"),
            rs.getDate("end_date"),
            rs.getDate("actual_return_date"),
            rs.getDouble("rental_amount"),
            rs.getDouble("security_deposit"),
            rs.getDouble("membership_discount"),
            rs.getDouble("long_rental_discount"),
            rs.getDouble("final_amount"),
            rs.getString("payment_status"),
            rs.getString("rental_status"),
            rs.getDouble("late_fee"),
            rs.getDouble("damage_charge"),
            rs.getString("damage_description"),
            rs.getDouble("total_charges"),
            rs.getDouble("refund_amount"),
            rs.getDouble("additional_payment"),
            rs.getString("created_by"),
            rs.getString("returned_by")
        );
    }
}