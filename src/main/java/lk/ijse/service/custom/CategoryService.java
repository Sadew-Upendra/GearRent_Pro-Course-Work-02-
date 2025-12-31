package lk.ijse.service.custom;

import java.util.ArrayList;
import lk.ijse.dto.CategoryDto;
import lk.ijse.service.SuperService;

public interface CategoryService extends SuperService {
    boolean addCategory(CategoryDto dto) throws Exception;
    String deleteCategory(String id) throws Exception;
    String updateCategory(CategoryDto dto) throws Exception;
    CategoryDto searchCategory(String id) throws Exception;
    ArrayList<CategoryDto> getAllCategories() throws Exception;
}