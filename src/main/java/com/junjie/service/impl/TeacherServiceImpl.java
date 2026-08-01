package com.junjie.service.impl;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.junjie.domain.po.Teacher;
import com.junjie.mapper.TeacherMapper;
import com.junjie.service.TeacherService;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Map;
import java.util.function.Function;

@Service
public class TeacherServiceImpl implements TeacherService {
    @Override
    public boolean saveBatch(Collection<Teacher> entityList, int batchSize) {
        return false;
    }

    @Override
    public boolean saveOrUpdateBatch(Collection<Teacher> entityList, int batchSize) {
        return false;
    }

    @Override
    public boolean updateBatchById(Collection<Teacher> entityList, int batchSize) {
        return false;
    }

    @Override
    public boolean saveOrUpdate(Teacher entity) {
        return false;
    }

    @Override
    public Teacher getOne(Wrapper<Teacher> queryWrapper, boolean throwEx) {
        return null;
    }

    @Override
    public Map<String, Object> getMap(Wrapper<Teacher> queryWrapper) {
        return Map.of();
    }

    @Override
    public <V> V getObj(Wrapper<Teacher> queryWrapper, Function<? super Object, V> mapper) {
        return null;
    }

    @Override
    public BaseMapper<Teacher> getBaseMapper() {
        return null;
    }

    @Override
    public Class<Teacher> getEntityClass() {
        return null;
    }
// 复杂业务逻辑在这里实现
}