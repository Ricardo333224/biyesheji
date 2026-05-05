package com.yb.dao;

import com.yb.entity.DiscussxianzhishangpinEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.DiscussxianzhishangpinVO;
import com.yb.entity.view.DiscussxianzhishangpinView;


/**
 * 闲置商品评论
 * 
 * @author 
 * @email 
 * @date 2026-03-30 15:37:44
 */
public interface DiscussxianzhishangpinDao extends BaseMapper<DiscussxianzhishangpinEntity> {
	
	List<DiscussxianzhishangpinVO> selectListVO(@Param("ew") QueryWrapper<DiscussxianzhishangpinEntity> wrapper);
	
	DiscussxianzhishangpinVO selectVO(@Param("ew") QueryWrapper<DiscussxianzhishangpinEntity> wrapper);
	
	List<DiscussxianzhishangpinView> selectListView(@Param("ew") QueryWrapper<DiscussxianzhishangpinEntity> wrapper);

	List<DiscussxianzhishangpinView> selectListView(Page page,@Param("ew") QueryWrapper<DiscussxianzhishangpinEntity> wrapper);

	
	DiscussxianzhishangpinView selectView(@Param("ew") QueryWrapper<DiscussxianzhishangpinEntity> wrapper);
	

}
