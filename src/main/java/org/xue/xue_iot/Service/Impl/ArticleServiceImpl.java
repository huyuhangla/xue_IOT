package org.xue.xue_iot.Service.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.xue.xue_iot.Exception.BusinessException;
import org.xue.xue_iot.Mapper.*;
import org.xue.xue_iot.Service.ArticleService;
import org.xue.xue_iot.pojo.*;

import java.util.List;

@Service
public class ArticleServiceImpl implements ArticleService {
    @Autowired
    private ArticleMapper articleMapper;
    @Autowired
    private TagMapper tagMapper;
    @Autowired
    private ArticleTagMapper articleTagMapper;
    @Autowired
    private CategoryMapper categoryMapper;
    @Autowired
    private ArticleCategoryMapper articleCategoryMapper;
    @Override
    @Transactional
    public Result createArticle(ArticleRequest request, String username) {
        List<String> tagNames = request.getTags();
        if(tagNames == null || tagNames.isEmpty()){
            throw new BusinessException(ErrorCode.PARAM_INVALID, "标签内容不能为空");
        }
        List<String> categoryNames = request.getCategories();
        if(categoryNames == null || categoryNames.isEmpty()){
            throw new BusinessException(ErrorCode.PARAM_INVALID, "分类内容不能为空");
        }
        if (request.getTitle() == null || request.getTitle().trim().isEmpty()) {
            throw new BusinessException(ErrorCode.PARAM_INVALID, "标题不能为空");
        }
        if (request.getContent() == null || request.getContent().trim().isEmpty()) {
            throw new BusinessException(ErrorCode.PARAM_INVALID, "正文内容不能为空");
        }
        Article article = new Article();
        article.setTitle(request.getTitle());
        article.setContent(request.getContent());
        article.setCoverUrl(request.getCoverUrl());
        article.setAuthor(username);
        articleMapper.insert(article);
        for(String tagName : tagNames){
            Tag tag = tagMapper.findByName(tagName);
            if(tag == null){
                tag = new Tag();
                tag.setName(tagName);
                tagMapper.insert(tag);
            }
            articleTagMapper.insert(article.getId(), tag.getId());
        }
        for(String categoryName : categoryNames){
            Category category = categoryMapper.findByName(categoryName);
            if(category == null){
                category = new Category();
                category.setName(categoryName);
                categoryMapper.insertCategory(category);
            }
            articleCategoryMapper.insert(article.getId(), category.getId());
        }
        return Result.success(articleMapper.findById(article.getId()));
    }

    @Override
    public Article getArticleById(Long id) {
        return articleMapper.findById(id);
    }

    @Override
    @Transactional
    public Result updateArticle(ArticleRequest request,Long id) {
        if(articleMapper.findById(id) == null){
            throw new BusinessException(ErrorCode.NOT_FOUND, "文章不存在");
        }
        if(request.getTags() == null){
            throw new BusinessException(ErrorCode.PARAM_INVALID, "标签内容不能为空");
        }
        if(request.getTitle() == null){
            throw new BusinessException(ErrorCode.PARAM_INVALID, "标题内容不能为空");
        }
        if(request.getContent() == null){
            throw new BusinessException(ErrorCode.PARAM_INVALID, "正文内容不能为空");
        }
        if(request.getCategories() == null){
            throw new BusinessException(ErrorCode.PARAM_INVALID, "分类内容不能为空");
        }
        articleMapper.update(request,id);
        articleTagMapper.deleteByArticleId(id);
        for(String newTag : request.getTags()){
            Tag tag = tagMapper.findByName(newTag);
            if(tag == null){
                tag = new Tag();
                tag.setName(newTag);
                tagMapper.insert(tag);
            }
            articleTagMapper.insert(id, tag.getId());
        }
        articleCategoryMapper.deleteByArticleId(id);
        for(String newCategory : request.getCategories()){
            Category category = categoryMapper.findByName(newCategory);
            if(category == null){
                category = new Category();
                category.setName(newCategory);
                categoryMapper.insertCategory(category);
            }
            articleCategoryMapper.insert(id, category.getId());
        }
        return Result.success(articleMapper.findById(id));
    }
}
