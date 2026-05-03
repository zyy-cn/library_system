package com.library.service.impl;

import com.library.common.BusinessException;
import com.library.entity.Category;
import com.library.mapper.CategoryMapper;
import com.library.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 图书分类业务实现类
 */
@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryMapper categoryMapper;

    @Override
    public List<Category> listAll() {
        return categoryMapper.selectAll();
    }

    @Override
    public Category getById(Long id) {
        if (id == null || id <= 0) {
            throw new BusinessException("分类 ID 不能为空");
        }
        Category category = categoryMapper.selectById(id);
        if (category == null) {
            throw new BusinessException("分类不存在");
        }
        return category;
    }

    @Override
    @Transactional
    public Long create(Category category) {
        if (category == null) {
            throw new BusinessException("分类信息不能为空");
        }
        if (!StringUtils.hasText(category.getName())) {
            throw new BusinessException("分类名称不能为空");
        }
        LocalDateTime now = LocalDateTime.now();
        category.setCreateTime(now);
        category.setUpdateTime(now);
        categoryMapper.insert(category);
        return category.getId();
    }

    @Override
    @Transactional
    public void update(Category category) {
        if (category == null || category.getId() == null) {
            throw new BusinessException("分类 ID 不能为空");
        }
        Category exists = categoryMapper.selectById(category.getId());
        if (exists == null) {
            throw new BusinessException("分类不存在");
        }
        category.setUpdateTime(LocalDateTime.now());
        categoryMapper.updateById(category);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (id == null || id <= 0) {
            throw new BusinessException("分类 ID 不能为空");
        }
        Category exists = categoryMapper.selectById(id);
        if (exists == null) {
            throw new BusinessException("分类不存在");
        }
        categoryMapper.deleteById(id);
    }
}
