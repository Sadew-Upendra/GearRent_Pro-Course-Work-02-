package lk.ijse.dao.custom.impl;

import java.sql.ResultSet;
import java.util.ArrayList;
import lk.ijse.dao.CrudUtil;
import lk.ijse.dao.custom.EquipmentDao;
import lk.ijse.entity.EquipmentEntity;

public class EquipmentDaoImpl implements EquipmentDao {
    @Override
    public boolean save(EquipmentEntity entity) throws Exception {
        return CrudUtil.executeUpdate(
            "INSERT INTO Equipment (equipment_id, equipment_code, category_id, branch_id, brand, model, purchase_year, daily_base_price, security_deposit, status) VALUES (?,?,?,?,?,?,?,?,?,?)",
            entity.getId(),
            entity.getCode(),
            entity.getCategory(),
            entity.getBranch(),
            entity.getBrand(),
            entity.getModel(),
            entity.getYear(),
            entity.getDailyPrice(),
            entity.getDeposit(),
            entity.getStatus()
        );
    }

    @Override
    public boolean update(EquipmentEntity entity) throws Exception {
        return CrudUtil.executeUpdate(
            "UPDATE Equipment SET equipment_code=?, category_id=?, branch_id=?, brand=?, model=?, purchase_year=?, daily_base_price=?, security_deposit=?, status=? WHERE equipment_id=?",
            entity.getCode(),
            entity.getCategory(),
            entity.getBranch(),
            entity.getBrand(),
            entity.getModel(),
            entity.getYear(),
            entity.getDailyPrice(),
            entity.getDeposit(),
            entity.getStatus(),
            entity.getId()
        );
    }

    @Override
    public boolean delete(String id) throws Exception {
        return CrudUtil.executeUpdate("DELETE FROM Equipment WHERE equipment_id=?", id);
    }

    @Override
    public EquipmentEntity search(String id) throws Exception {
        ResultSet rs = CrudUtil.executeQuery("SELECT * FROM Equipment WHERE equipment_id=?", id);
        if (rs.next()) {
            return new EquipmentEntity(
                rs.getString("equipment_id"),
                rs.getString("equipment_code"),
                rs.getString("category_id"),
                rs.getString("branch_id"),
                rs.getString("brand"),
                rs.getString("model"),
                rs.getInt("purchase_year"),
                rs.getDouble("daily_base_price"),
                rs.getDouble("security_deposit"),
                rs.getString("status")
            );
        }
        return null;
    }

    @Override
    public ArrayList<EquipmentEntity> getAll() throws Exception {
        ResultSet rs = CrudUtil.executeQuery("SELECT * FROM Equipment ORDER BY equipment_id ASC");
        ArrayList<EquipmentEntity> equipmentList = new ArrayList<>();
        while (rs.next()) {
            EquipmentEntity equipment = new EquipmentEntity(
                rs.getString("equipment_id"),
                rs.getString("equipment_code"),
                rs.getString("category_id"),
                rs.getString("branch_id"),
                rs.getString("brand"),
                rs.getString("model"),
                rs.getInt("purchase_year"),
                rs.getDouble("daily_base_price"),
                rs.getDouble("security_deposit"),
                rs.getString("status")
            );
            equipmentList.add(equipment);
        }
        return equipmentList;
    }
}

    /*
    @Override
    public boolean save(EquipmentDto entity) throws Exception {
        String sql = "INSERT INTO equipment VALUES (?,?,?,?,?,?,?,?,?,?)";
        PreparedStatement ps = DBConnection.getInstance()
                .getConnection().prepareStatement(sql);
        ps.setString(1, entity.getId());
        ps.setString(2, entity.getCode());
        ps.setString(3, entity.getCategory());
        ps.setString(4, entity.getBranch());
        ps.setString(5, entity.getBrand());
        ps.setString(6, entity.getModel());
        ps.setInt(7, entity.getYear());
        ps.setDouble(8, entity.getDailyPrice());
        ps.setDouble(9, entity.getDeposit());
        ps.setString(10, entity.getStatus());
        return ps.executeUpdate() > 0;
    }

    @Override
    public boolean update(EquipmentDto entity) throws Exception {
        String sql = "UPDATE equipment SET code=?, category=?, branch=?, brand=?, model=?, year=?, dailyPrice=?, deposit=?, status=? WHERE id=?";
        PreparedStatement ps = DBConnection.getInstance()
                .getConnection().prepareStatement(sql);
        ps.setString(1, entity.getCode());
        ps.setString(2, entity.getCategory());
        ps.setString(3, entity.getBranch());
        ps.setString(4, entity.getBrand());
        ps.setString(5, entity.getModel());
        ps.setInt(6, entity.getYear());
        ps.setDouble(7, entity.getDailyPrice());
        ps.setDouble(8, entity.getDeposit());
        ps.setString(9, entity.getStatus());
        ps.setString(10, entity.getId());
        return ps.executeUpdate() > 0;
    }

    @Override
    public boolean delete(String id) throws Exception {
        String sql = "DELETE FROM equipment WHERE id=?";
        PreparedStatement ps = DBConnection.getInstance()
                .getConnection().prepareStatement(sql);
        ps.setString(1, id);
        return ps.executeUpdate() > 0;
    }

    @Override
    public EquipmentDto search(String id) throws Exception {
        String sql = "SELECT * FROM equipment WHERE id=?";
        PreparedStatement ps = DBConnection.getInstance()
                .getConnection().prepareStatement(sql);
        ps.setString(1, id);
        var rs = ps.executeQuery();
        if (rs.next()) {
            return new EquipmentDto(
                    rs.getString("id"),
                    rs.getString("code"),
                    rs.getString("category"),
                    rs.getString("branch"),
                    rs.getString("brand"),
                    rs.getString("model"),
                    rs.getInt("year"),
                    rs.getDouble("dailyPrice"),
                    rs.getDouble("deposit"),
                    rs.getString("status")
            );
        }
        return null;
    }

    @Override
    public ArrayList<EquipmentDto> getAll() throws Exception {
        String sql = "SELECT * FROM equipment";
        PreparedStatement ps = DBConnection.getInstance()
                .getConnection().prepareStatement(sql);
        var rs = ps.executeQuery();
        ArrayList<EquipmentDto> equipmentList = new ArrayList<>();
        while (rs.next()) {
            EquipmentDto equipment = new EquipmentDto(
                    rs.getString("id"),
                    rs.getString("code"),
                    rs.getString("category"),
                    rs.getString("branch"),
                    rs.getString("brand"),
                    rs.getString("model"),
                    rs.getInt("year"),
                    rs.getDouble("dailyPrice"),
                    rs.getDouble("deposit"),
                    rs.getString("status")
            );
            equipmentList.add(equipment);
        }
        return equipmentList;
    }
    */
