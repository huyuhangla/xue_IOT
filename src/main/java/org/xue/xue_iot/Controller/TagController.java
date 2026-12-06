package org.xue.xue_iot.Controller;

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

public class TagController {
    @Autowired
    private TagService tagService;
    @GetMapping("/getall")
    public Result getAllTags() {
        List<Tag> tag = tagService.getAllTags();
        if (tag == null) {
            return Result.fail("目前没有一个标签");
        } else {
            return Result.success(tag);
        }
    }
}
