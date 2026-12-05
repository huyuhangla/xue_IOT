package org.xue.xue_iot.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@AllArgsConstructor
@NoArgsConstructor
@Data
public class ArticleRequest {
    private String title;
    private String content;
    private String coverUrl;
    private List<String> tags;
    private List<String> categories;
}
