package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.XianzhishangpinEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.XianzhishangpinVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.XianzhishangpinView;


/**
 * 闲置商品
 *
 * @author 
 * @email 
 * @date 2026-03-30 15:37:43
 */
public interface XianzhishangpinService extends IService<XianzhishangpinEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<XianzhishangpinVO> selectListVO(QueryWrapper<XianzhishangpinEntity> wrapper);
   	
   	XianzhishangpinVO selectVO(@Param("ew") QueryWrapper<XianzhishangpinEntity> wrapper);
   	
   	List<XianzhishangpinView> selectListView(QueryWrapper<XianzhishangpinEntity> wrapper);
   	
   	XianzhishangpinView selectView(@Param("ew") QueryWrapper<XianzhishangpinEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<XianzhishangpinEntity> wrapper);

   	

    List<Map<String, Object>> selectValue(Map<String, Object> params,QueryWrapper<XianzhishangpinEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,QueryWrapper<XianzhishangpinEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,QueryWrapper<XianzhishangpinEntity> wrapper);



}

