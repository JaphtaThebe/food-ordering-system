package com.jumpstart.foodorderingsystem.service;
import com.jumpstart.foodorderingsystem.dto.DataTransferObject;

import java.util.List;

public interface Service {

    List<DataTransferObject> getAllCategories();
    DataTransferObject getCategoryById(Long id);

    DataTransferObject addCategory(DataTransferObject dto);
    DataTransferObject updateCategory(Long id, DataTransferObject dto);
    void deleteCategory(Long id);
}
