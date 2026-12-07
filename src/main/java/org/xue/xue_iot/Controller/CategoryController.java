package org.xue.xue_iot.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.xue.xue_iot.Service.CategoryService;
import org.xue.xue_iot.pojo.Result;

/*1. **创建分类**

        * 字段：分类名称（唯一、不能为空）
        * **权限**：仅登录用户可创建（普通用户即可）
        2. **查询所有分类**

        * 返回所有分类及其下文章数量统计
3. **删除分类**

        * **权限**：仅作者本人可删除
   * **限制**：仅当该分类下无文章时方可删除*/
@RestController
@RequestMapping("/api/v1/category")
public class CategoryController {
    @Autowired
    private CategoryService categoryService;

    @PostMapping("/creat")
    public Result createCategory(String name) {
        return categoryService.insertCategory(name);
    }
    @GetMapping("/getall")
    public Result getAllCategories() {
        return categoryService.getAllCategories();
    }
    @DeleteMapping("/delete")
    public Result deleteCategory(Long id) {
        return categoryService.deleteCategory(id);
    }
}
