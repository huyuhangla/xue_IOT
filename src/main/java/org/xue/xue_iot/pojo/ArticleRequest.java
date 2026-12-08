package org.xue.xue_iot.pojo;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@AllArgsConstructor
@NoArgsConstructor
@Data
public class ArticleRequest {
    @NotBlank(message = "标题不能为空")
    private String title;
    @NotBlank(message = "内容不能为空")
    private String content;
    private String coverUrl;
    @NotEmpty(message = "标签不能为空")
    private List<String> tags;
    @NotEmpty(message = "分类不能为空")
    private List<String> categories;
}
