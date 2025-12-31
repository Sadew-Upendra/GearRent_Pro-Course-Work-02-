package lk.ijse.dao.custom.impl;

import java.sql.ResultSet;
import java.util.ArrayList;
import lk.ijse.dao.CrudUtil;
import lk.ijse.dao.custom.BranchDao;
import lk.ijse.entity.BranchEntity;

public class BranchDaoImpl implements BranchDao {
    @Override
    public boolean save(BranchEntity entity) throws Exception {
        return CrudUtil.executeUpdate(
            "INSERT INTO Branch (branch_id, branch_name, address) VALUES (?,?,?)",
            entity.getBranchId(),
            entity.getBranchName(),
            entity.getAddress()
        );
    }

    @Override
    public boolean update(BranchEntity entity) throws Exception {
        return CrudUtil.executeUpdate(
            "UPDATE Branch SET branch_name=?, address=? WHERE branch_id=?",
            entity.getBranchName(),
            entity.getAddress(),
            entity.getBranchId()
        );
    }

    @Override
    public boolean delete(String id) throws Exception {
        return CrudUtil.executeUpdate("DELETE FROM Branch WHERE branch_id=?", id);
    }

    @Override
    public BranchEntity search(String id) throws Exception {
        ResultSet rs = CrudUtil.executeQuery("SELECT * FROM Branch WHERE branch_id=?", id);
        if (rs.next()) {
            return new BranchEntity(
                rs.getString("branch_id"),
                rs.getString("branch_name"),
                rs.getString("address")
            );
        }
        return null;
    }

    @Override
    public ArrayList<BranchEntity> getAll() throws Exception {
        ArrayList<BranchEntity> branches = new ArrayList<>();
        ResultSet rs = CrudUtil.executeQuery("SELECT * FROM Branch ORDER BY branch_id ASC");
        while (rs.next()) {
            branches.add(new BranchEntity(
                rs.getString("branch_id"),
                rs.getString("branch_name"),
                rs.getString("address")
            ));
        }
        return branches;
    }
}
