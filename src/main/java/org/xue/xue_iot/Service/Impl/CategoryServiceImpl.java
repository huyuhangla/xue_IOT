package org.xue.xue_iot.Service.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.xue.xue_iot.Exception.BusinessException;
import org.xue.xue_iot.Mapper.CategoryMapper;
import org.xue.xue_iot.Service.CategoryService;
import org.xue.xue_iot.pojo.Category;
import org.xue.xue_iot.pojo.ErrorCode;
import org.xue.xue_iot.pojo.Result;
import org.xue.xue_iot.utils.PermissionUtil;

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
    @Override
    public Result insertCategory(String name) {
        if(name == null || name.isEmpty()){
            throw new BusinessException(ErrorCode.PARAM_INVALID, "分类名称不能为空");
        }
        String creatorName = PermissionUtil.getCurrentUsername();
        Category category = new Category();
        category.setCreator(creatorName);
        category.setName(name);
        categoryMapper.insertCategory(category);
        return Result.success(category);
    }

    @Override
    public Result getAllCategories() {
        return Result.success(categoryMapper.getAllCategories());
    }

    @Override
    public Result deleteCategory(Long id) {
        PermissionUtil.isCategoryOwner(id);
        //判断该分类下是否有文章
        if(categoryMapper.getCount(id) != 0){
            throw new BusinessException(ErrorCode.PARAM_INVALID, "该分类下存在文章，请先删除文章");
        }
        return Result.success("删除分类成功");
    }
}
