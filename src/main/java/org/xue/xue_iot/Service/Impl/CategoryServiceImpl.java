package org.xue.xue_iot.Service.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.xue.xue_iot.Mapper.CategoryMapper;
import org.xue.xue_iot.Service.CategoryService;
import org.xue.xue_iot.pojo.Category;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {
    @Autowired
    private CategoryMapper categoryMapper;
    @Override
    public List<String> getAllCategoriesById(Long id) {
        return categoryMapper.getAllCategoriesById(id);
    }

    @Override
    public Category getCategoryByName(String name) {
        return categoryMapper.findByName(name);
    }
}
