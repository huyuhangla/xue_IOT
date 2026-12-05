package org.xue.xue_iot.Service;

import org.xue.xue_iot.pojo.Category;

import java.util.List;

public interface CategoryService {
    public List<String> getAllCategoriesById(Long id);
    public Category getCategoryByName(String name);
}
