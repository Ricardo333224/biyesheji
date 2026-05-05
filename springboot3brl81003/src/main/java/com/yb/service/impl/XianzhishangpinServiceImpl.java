package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.XianzhishangpinDao;
import com.yb.entity.XianzhishangpinEntity;
import com.yb.service.XianzhishangpinService;
import com.yb.entity.vo.XianzhishangpinVO;
import com.yb.entity.view.XianzhishangpinView;

@Service("xianzhishangpinService")
public class XianzhishangpinServiceImpl extends ServiceImpl<XianzhishangpinDao, XianzhishangpinEntity> implements XianzhishangpinService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<XianzhishangpinEntity> page = baseMapper.selectPage(new Query<XianzhishangpinEntity>(params).getPage(),new QueryWrapper<XianzhishangpinEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<XianzhishangpinEntity> wrapper) {
        Page<XianzhishangpinEntity> page = baseMapper.selectPage(new Query<XianzhishangpinEntity>(params).getPage(),wrapper);
        Page<XianzhishangpinView> pageVo = (Page<XianzhishangpinView>)page.convert(XianzhishangpinView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<XianzhishangpinVO> selectListVO(QueryWrapper<XianzhishangpinEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public XianzhishangpinVO selectVO(QueryWrapper<XianzhishangpinEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<XianzhishangpinView> selectListView(QueryWrapper<XianzhishangpinEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public XianzhishangpinView selectView(QueryWrapper<XianzhishangpinEntity> wrapper) {
        XianzhishangpinEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new XianzhishangpinView(entity);
        } else {
            return null;
        }
	}

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, QueryWrapper<XianzhishangpinEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, QueryWrapper<XianzhishangpinEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, QueryWrapper<XianzhishangpinEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
