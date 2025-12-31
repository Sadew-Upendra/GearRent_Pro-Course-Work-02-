package lk.ijse.dao.custom;

import lk.ijse.dao.CrudDao;
import lk.ijse.entity.RentalEntity;
import java.util.ArrayList;

public interface RentalDao extends CrudDao<RentalEntity, String> {
    ArrayList<RentalEntity> getOverdueRentals() throws Exception;
    ArrayList<RentalEntity> getActiveRentals() throws Exception;
    boolean updateOverdueStatus() throws Exception;
}