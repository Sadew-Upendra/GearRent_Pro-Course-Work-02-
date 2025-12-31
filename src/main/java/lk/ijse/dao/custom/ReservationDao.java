package lk.ijse.dao.custom;

import lk.ijse.dao.CrudDao;
import lk.ijse.entity.ReservationEntity;
import java.util.ArrayList;

public interface ReservationDao extends CrudDao<ReservationEntity, String> {
    ArrayList<ReservationEntity> getActiveReservations() throws Exception;
    boolean updateStatus(String id, String status) throws Exception;
}