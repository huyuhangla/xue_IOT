package org.xue.xue_iot.Service;

import org.xue.xue_iot.pojo.Category;
import org.xue.xue_iot.pojo.Result;

import java.util.List;

public interface CategoryService {
    public List<String> getAllCategoriesById(Long id);
    public Category getCategoryByName(String name);
    public Result insertCategory(String name);
    public Result getAllCategories();
    public Result deleteCategory(Long id);
}
