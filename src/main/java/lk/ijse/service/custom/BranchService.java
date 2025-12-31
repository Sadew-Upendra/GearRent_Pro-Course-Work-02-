package lk.ijse.service.custom;

import java.util.ArrayList;

import lk.ijse.dto.BranchDto;
import lk.ijse.service.SuperService;

public interface BranchService extends SuperService {
    public boolean addBranch(BranchDto branch) throws Exception;
    public String deleteBranch(String id) throws Exception;
    public String updateBranch(BranchDto branch) throws Exception;
    public BranchDto searchBranch(String id) throws Exception;
    public ArrayList<BranchDto> getAllBranches() throws Exception;
}
