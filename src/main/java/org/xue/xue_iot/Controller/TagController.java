package org.xue.xue_iot.Controller;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.xue.xue_iot.Service.TagService;
import org.xue.xue_iot.pojo.Result;
import org.xue.xue_iot.pojo.Tag;

import java.util.List;

/*2. **查询所有标签**

        * 返回系统中所有标签及其被引用的次数*/
@RestController
@RequestMapping("/api/v1/tag")
@io.swagger.v3.oas.annotations.tags.Tag(name = "标签管理", description = "查询所有标签及其引用次数")

public class TagController {
    @Autowired
    private TagService tagService;
    @GetMapping("/getall")
    @Operation(summary = "查询所有标签", description = "返回系统中所有标签及其被引用的次数")
    public Result getAllTags() {
        List<Tag> tag = tagService.getAllTags();
        return Result.success(tag);
    }
}
