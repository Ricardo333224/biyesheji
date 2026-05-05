package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.DiscussxianzhishangpinDao;
import com.yb.entity.DiscussxianzhishangpinEntity;
import com.yb.service.DiscussxianzhishangpinService;
import com.yb.entity.vo.DiscussxianzhishangpinVO;
import com.yb.entity.view.DiscussxianzhishangpinView;

@Service("discussxianzhishangpinService")
public class DiscussxianzhishangpinServiceImpl extends ServiceImpl<DiscussxianzhishangpinDao, DiscussxianzhishangpinEntity> implements DiscussxianzhishangpinService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DiscussxianzhishangpinEntity> page = baseMapper.selectPage(new Query<DiscussxianzhishangpinEntity>(params).getPage(),new QueryWrapper<DiscussxianzhishangpinEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<DiscussxianzhishangpinEntity> wrapper) {
        Page<DiscussxianzhishangpinEntity> page = baseMapper.selectPage(new Query<DiscussxianzhishangpinEntity>(params).getPage(),wrapper);
        Page<DiscussxianzhishangpinView> pageVo = (Page<DiscussxianzhishangpinView>)page.convert(DiscussxianzhishangpinView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<DiscussxianzhishangpinVO> selectListVO(QueryWrapper<DiscussxianzhishangpinEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public DiscussxianzhishangpinVO selectVO(QueryWrapper<DiscussxianzhishangpinEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<DiscussxianzhishangpinView> selectListView(QueryWrapper<DiscussxianzhishangpinEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DiscussxianzhishangpinView selectView(QueryWrapper<DiscussxianzhishangpinEntity> wrapper) {
        DiscussxianzhishangpinEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new DiscussxianzhishangpinView(entity);
        } else {
            return null;
        }
	}


}
