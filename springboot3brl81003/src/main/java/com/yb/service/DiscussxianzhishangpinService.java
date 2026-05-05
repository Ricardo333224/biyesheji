package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.DiscussxianzhishangpinEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.DiscussxianzhishangpinVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.DiscussxianzhishangpinView;


/**
 * 闲置商品评论
 *
 * @author 
 * @email 
 * @date 2026-03-30 15:37:44
 */
public interface DiscussxianzhishangpinService extends IService<DiscussxianzhishangpinEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiscussxianzhishangpinVO> selectListVO(QueryWrapper<DiscussxianzhishangpinEntity> wrapper);
   	
   	DiscussxianzhishangpinVO selectVO(@Param("ew") QueryWrapper<DiscussxianzhishangpinEntity> wrapper);
   	
   	List<DiscussxianzhishangpinView> selectListView(QueryWrapper<DiscussxianzhishangpinEntity> wrapper);
   	
   	DiscussxianzhishangpinView selectView(@Param("ew") QueryWrapper<DiscussxianzhishangpinEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<DiscussxianzhishangpinEntity> wrapper);

   	

}

