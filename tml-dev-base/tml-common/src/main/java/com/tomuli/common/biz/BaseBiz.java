package com.tomuli.common.biz;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tomuli.common.util.EntityUtils;
import org.springframework.beans.factory.annotation.Autowired;

public abstract class BaseBiz<M extends BaseMapper<T>, T> {

    @Autowired
    protected M mapper;

    public void insertSelective(T entity) {
        EntityUtils.setCreatAndUpdatInfo(entity);
        mapper.insert(entity);
    }

//    public void updateSelectiveById(T entity) {
//        EntityUtils.setUpdatedInfo(entity);
//        mapper.updateByPrimaryKeySelective(entity);
//
//    }

}
