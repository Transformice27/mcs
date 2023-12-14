package com.tomuli.common.biz;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tomuli.common.util.EntityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import tk.mybatis.mapper.common.Mapper;

public abstract class BaseBiz<M extends BaseMapper<T>, T> {

    @Autowired
    protected M mapper;

    public void insert(T entity) {
        EntityUtils.setCreatAndUpdatInfo(entity);
    }

}
