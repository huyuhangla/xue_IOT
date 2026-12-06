package org.xue.xue_iot.Service.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.xue.xue_iot.Exception.BusinessException;
import org.xue.xue_iot.Mapper.*;
import org.xue.xue_iot.Service.ArticleService;
import org.xue.xue_iot.pojo.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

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
    @Autowired
    private CommentMapper commentMapper;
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

    @Override
    public Long countArticle(String category, String tag) {
        return articleMapper.countArticle(category, tag);
    }

    @Override
    public Result findArticleByPage(int size, int page, String category, String tag,String sort) {
        /* 支持按**分类**筛选、按**标签**筛选
                * 支持按**发布时间**排序（升序/降序）
   * 返回字段需包含：文章ID、标题、作者名、分类名、标签列表、创建时间、评论数
                * 分页参数：`page`（页码，从1开始）、`size`（每页条数，默认10）*/

        int offset = (page - 1) * size;
        Long total = articleMapper.countArticle(category, tag);
        int pages = (int)Math.ceil((double)total/size);
        if( page>pages || page < 1){
            throw new BusinessException(ErrorCode.PARAM_INVALID, "页码超出范围,一共有"+pages+"页");
        }
        if(size < 0 || size > 100){
            throw new BusinessException(ErrorCode.PARAM_INVALID, "每页条数超出范围");
        }
        if(!sort.equals("ASC") && !sort.equals("DESC")){
            throw new BusinessException(ErrorCode.PARAM_INVALID, "排序参数只能为ASC或者DESC");
        }
        List<Map<String,Object>> rows =new ArrayList<>();
        if(total > 0){
            rows = articleMapper.findArticleByPage(offset,size,page,category,tag,sort);
            for(Map<String,Object> row : rows){
                String tagStr =(String) row.get("tags");
                String categoryStr =(String) row.get("category");
                if(tagStr == null){
                    row.put("tags",List.of());
                }
                else{
                    row.put("tags",List.of(tagStr.split(",")));
                }
                if(categoryStr == null){
                    row.put("category",List.of());
                }
                else{
                    row.put("category",List.of(categoryStr.split(",")));
                }
                Long articleId = (Long) row.get("id");
                List<Comment> comments = commentMapper.findByArticleId(articleId);
                row.put("comments",comments);
            }
        }
        return Result.success(Map.of("total",total,"page",page,"size",size,"pages",(total+size-1)/size,"data",rows));
    }
}
