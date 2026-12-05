package org.xue.xue_iot.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Comment {
    private Long id;
    private String username;
    private String content;
    private LocalDateTime createTime;
    private Long articleId;
}
