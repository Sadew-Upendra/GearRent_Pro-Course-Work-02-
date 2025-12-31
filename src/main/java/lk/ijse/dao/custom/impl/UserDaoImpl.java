package lk.ijse.dao.custom.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import lk.ijse.dao.CrudUtil;
import lk.ijse.dao.custom.UserDao;
import lk.ijse.db.DBConnection;
import lk.ijse.entity.UserEntity;

public class UserDaoImpl implements UserDao {
    public UserEntity authenticate(String username, String password) throws SQLException, ClassNotFoundException {
        String sql = "SELECT * FROM User WHERE username = ? AND password = ? AND status = 'Active'";
        
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, username);
            stmt.setString(2, password);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return extractUserFromResultSet(rs);
                }
            }
        }
        return null;
    }

    @Override
    public boolean save(UserEntity entity) throws Exception {
        return CrudUtil.execute(
            "INSERT INTO User (username, password, full_name, email, role, branch_id, status) VALUES (?, ?, ?, ?, ?, ?, ?)",
            entity.getUserName(),
            entity.getPassword(),
            entity.getFullName(),
            entity.getEmail(),
            entity.getRole(),
            entity.getBranchId() != null ? entity.getBranchId() : null,
            entity.getStatus());
    }

    @Override
    public boolean update(UserEntity entity) throws Exception {
         return CrudUtil.execute(
            "UPDATE User SET username = ?, full_name = ?, email = ?, role = ?, branch_id = ?, status = ? WHERE user_id = ?",
            entity.getUserName(),
            entity.getFullName(),
            entity.getEmail(),
            entity.getRole(),
            entity.getBranchId() != null ? entity.getBranchId() : null,
            entity.getStatus(),
            entity.getUserId());
    }

    @Override
    public boolean delete(String id) throws Exception {
        return CrudUtil.execute("DELETE FROM User WHERE user_id = ?", Integer.parseInt(id));
    }

    @Override
    public UserEntity search(String id) throws Exception {
        ResultSet rs = CrudUtil.execute("SELECT * FROM User WHERE user_id = ?", Integer.parseInt(id));
        if (rs.next()) {
            return extractUserFromResultSet(rs);
        }
        return null;
    }

    @Override
    public ArrayList<UserEntity> getAll() throws Exception {
        ArrayList<UserEntity> users = new ArrayList<>();
        ResultSet rs = CrudUtil.execute("SELECT * FROM User ORDER BY full_name");
        while (rs.next()) {
            users.add(extractUserFromResultSet(rs));
        }
        return users;
    }

    private UserEntity extractUserFromResultSet(ResultSet rs) throws SQLException {
    UserEntity user = new UserEntity();

    user.setUserId(rs.getString("user_id"));
    user.setUserName(rs.getString("username"));
    user.setPassword(rs.getString("password"));
    user.setFullName(rs.getString("full_name"));
    user.setEmail(rs.getString("email"));
    user.setRole(rs.getString("role"));

    //Integer branchId = rs.getObject("branch_id", Integer.class);
    //user.setBranchId(branchId); // safe for NULL
    user.setBranchId(rs.getString("branch_id"));

    user.setStatus(rs.getString("status"));

    return user;
}
    /*
    public UserEntity authenticate(String username, String password) throws SQLException {
        String sql = "SELECT * FROM User WHERE username = ? AND password = ? AND status = 'Active'";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, username);
            stmt.setString(2, password);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return extractUserFromResultSet(rs);
                }
            }
        }
        return null;
    }
    
    public List<UserEntity> getAllUsers() throws SQLException {
        List<UserEntity> users = new ArrayList<>();
        String sql = "SELECT * FROM User ORDER BY full_name";
        
        try (Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                users.add(extractUserFromResultSet(rs));
            }
        }
        return users;
    }

    public UserEntity getUserById(int userId) throws SQLException {
        String sql = "SELECT * FROM User WHERE user_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, userId);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return extractUserFromResultSet(rs);
                }
            }
        }
        return null;
    }

    public boolean createUser(UserEntity user) throws SQLException {
        String sql = "INSERT INTO User (username, password, full_name, email, role, branch_id, status) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, user.getUserName());
            stmt.setString(2, user.getPassword());
            stmt.setString(3, user.getFullName());
            stmt.setString(4, user.getEmail());
            stmt.setString(5, user.getRole());
            if (user.getBranchId() != null) {
                stmt.setInt(6, user.getBranchId());
            } else {
                stmt.setNull(6, Types.INTEGER);
            }
            stmt.setString(7, user.getStatus());
            
            return stmt.executeUpdate() > 0;
        }
    }

    public boolean updateUser(UserEntity user) throws SQLException {
        String sql = "UPDATE User SET username = ?, full_name = ?, email = ?, role = ?, " +
                     "branch_id = ?, status = ? WHERE user_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, user.getUserName());
            stmt.setString(2, user.getFullName());
            stmt.setString(3, user.getEmail());
            stmt.setString(4, user.getRole());
            if (user.getBranchId() != null) {
                stmt.setInt(5, user.getBranchId());
            } else {
                stmt.setNull(5, Types.INTEGER);
            }
            stmt.setString(6, user.getStatus());
            stmt.setInt(7, user.getUserId());
            
            return stmt.executeUpdate() > 0;
        }
    }

    private UserEntity extractUserFromResultSet(ResultSet rs) throws SQLException {
        UserEntity user = new UserEntity();
        user.setUserId(rs.getInt("user_id"));
        user.setUserName(rs.getString("username"));
        user.setPassword(rs.getString("password"));
        user.setFullName(rs.getString("full_name"));
        user.setEmail(rs.getString("email"));
        user.setRole(rs.getString("role"));
        user.setBranchId(rs.getObject("branch_id", Integer.class));
        user.setStatus(rs.getString("status"));
        user.setCreatedAt(rs.getTimestamp("created_at"));
        return user;
    }
    */
}
