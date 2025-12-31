package lk.ijse.service.custom.impl;

import java.util.ArrayList;
import lk.ijse.dao.DaoFactory;
import lk.ijse.dao.custom.CustomerDao;
import lk.ijse.dto.CustomerDto;
import lk.ijse.entity.CustomerEntity;
import lk.ijse.service.custom.CustomerService;

public class CustomerServiceImpl implements CustomerService {
    private CustomerDao customerDao = (CustomerDao) DaoFactory.getInstance().getDao(DaoFactory.DaoType.CUSTOMER);

    @Override
    public boolean addCustomer(CustomerDto dto) throws Exception {
        CustomerEntity entity = new CustomerEntity(
            dto.getId(),
            dto.getName(),
            dto.getNic() != null ? dto.getNic() : "",
            dto.getPhone(),
            dto.getEmail(),
            dto.getAddress(),
            1, // Default membership
            dto.getStatus()
        );
        return customerDao.save(entity);
    }

    @Override
    public String deleteCustomer(String id) throws Exception {
        boolean ok = customerDao.delete(id);
        return ok ? "Deleted" : "Not Deleted";
    }

    @Override
    public String updateCustomer(CustomerDto dto) throws Exception {
        CustomerEntity entity = new CustomerEntity(
            dto.getId(),
            dto.getName(),
            dto.getNic() != null ? dto.getNic() : "",
            dto.getPhone(),
            dto.getEmail(),
            dto.getAddress(),
            1,
            dto.getStatus()
        );
        boolean ok = customerDao.update(entity);
        return ok ? "Updated" : "Not Updated";
    }

    @Override
    public CustomerDto searchCustomer(String id) throws Exception {
        CustomerEntity e = customerDao.search(id);
        if (e == null) return null;
        return new CustomerDto(
            e.getCustomerId(),
            e.getName(),
            e.getNicPassport(),
            e.getAddress(),
            e.getContactNo(),
            e.getEmail(),
            e.getStatus(),
            "Standard" // Default membership level name
        );
    }

    @Override
    public ArrayList<CustomerDto> getAllCustomers() throws Exception {
        ArrayList<CustomerEntity> entities = customerDao.getAll();
        ArrayList<CustomerDto> dtos = new ArrayList<>();
        for (CustomerEntity e : entities) {
            dtos.add(new CustomerDto(
                e.getCustomerId(),
                e.getName(),
                e.getNicPassport(),
                e.getAddress(),
                e.getContactNo(),
                e.getEmail(),
                e.getStatus(),
                "Standard" // Default membership level name
            ));
        }
        return dtos;
    }
}