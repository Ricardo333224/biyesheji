package com.yb.dao;

import com.yb.entity.XianzhishangpinEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.XianzhishangpinVO;
import com.yb.entity.view.XianzhishangpinView;


/**
 * 闲置商品
 * 
 * @author 
 * @email 
 * @date 2026-03-30 15:37:43
 */
public interface XianzhishangpinDao extends BaseMapper<XianzhishangpinEntity> {
	
	List<XianzhishangpinVO> selectListVO(@Param("ew") QueryWrapper<XianzhishangpinEntity> wrapper);
	
	XianzhishangpinVO selectVO(@Param("ew") QueryWrapper<XianzhishangpinEntity> wrapper);
	
	List<XianzhishangpinView> selectListView(@Param("ew") QueryWrapper<XianzhishangpinEntity> wrapper);

	List<XianzhishangpinView> selectListView(Page page,@Param("ew") QueryWrapper<XianzhishangpinEntity> wrapper);

	
	XianzhishangpinView selectView(@Param("ew") QueryWrapper<XianzhishangpinEntity> wrapper);
	

    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") QueryWrapper<XianzhishangpinEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") QueryWrapper<XianzhishangpinEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") QueryWrapper<XianzhishangpinEntity> wrapper);



}
