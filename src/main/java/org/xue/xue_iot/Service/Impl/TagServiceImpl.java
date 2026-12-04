package org.xue.xue_iot.Service.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.xue.xue_iot.Mapper.TagMapper;
import org.xue.xue_iot.Service.TagService;
import org.xue.xue_iot.pojo.Tag;

import java.util.List;

@Service
public class TagServiceImpl implements TagService {
    @Autowired
    private TagMapper tagMapper;
    @Override
    public List<Tag> getAllTags() {
        return tagMapper.getAllTags();
    }

    @Override
    public List<String> findByArticleId(Long id) {
        return tagMapper.findByArticleId(id);
    }
}
