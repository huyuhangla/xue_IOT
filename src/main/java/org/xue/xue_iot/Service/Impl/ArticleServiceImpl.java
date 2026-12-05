package org.xue.xue_iot.Service.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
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
    public void createArticle(ArticleRequest request, String username) {
        Article article = new Article();
        article.setTitle(request.getTitle());
        article.setContent(request.getContent());
        article.setCoverUrl(request.getCoverUrl());
        article.setAuthor(username);
        articleMapper.insert(article);

        List<String> tagNames = request.getTags();
        if (tagNames != null) {
            for (String tagName : tagNames) {
                Tag tag = tagMapper.findByName(tagName);
                if (tag == null) {
                    tag = new Tag();
                    tag.setName(tagName);
                    tagMapper.insert(tag);
                }
                articleTagMapper.insert(article.getId(), tag.getId());
            }
        }
        List<String> categoryNames = request.getCategories();
        if(categoryNames != null){
            for(String categoryName : categoryNames){
                Category category = categoryMapper.findByName(categoryName);
                if(category == null){
                    category = new Category();
                    category.setName(categoryName);
                    categoryMapper.insertCategory(category);
                }
                articleCategoryMapper.insert(article.getId(), category.getId());
            }
        }
    }

    @Override
    public Article getArticleById(Long id) {
        return articleMapper.findById(id);
    }

    @Override
    @Transactional
    public Result updateArticle(ArticleRequest request,Long id) {
        articleMapper.update(request, id);
        //对标签的删除
        if (request.getTags() != null) {
            articleTagMapper.deleteByArticleId(id);
            List<String> newTags = request.getTags();
            for(String newTag : newTags){
                Tag tag = tagMapper.findByName(newTag);
                if(tag == null){
                    tag = new Tag();
                    tag.setName(newTag);
                    tagMapper.insert(tag);
                }
                articleTagMapper.insert(id, tag.getId());
            }
        }
        //对分类的删除
        if (request.getCategories() != null) {
            articleCategoryMapper.deleteByArticleId(id);
            List<String> newCategories = request.getCategories();
            for(String newCategory : newCategories){
                Category category = categoryMapper.findByName(newCategory);
                if(category == null){
                    category = new Category();
                    category.setName(newCategory);
                    categoryMapper.insertCategory(category);
                }
                articleCategoryMapper.insert(id, category.getId());
            }
        }
        return Result.success(articleMapper.findById(id));
    }
}
