package org.xue.xue_iot.Service;

import org.xue.xue_iot.pojo.Tag;

import java.util.List;

public interface TagService {
    public List<Tag> getAllTags();
    public List<String> findByArticleId(Long id);
}
