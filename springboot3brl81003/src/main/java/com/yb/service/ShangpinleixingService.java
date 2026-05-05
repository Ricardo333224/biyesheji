package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.ShangpinleixingEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.ShangpinleixingVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.ShangpinleixingView;


/**
 * 商品类型
 *
 * @author 
 * @email 
 * @date 2026-03-30 15:37:43
 */
public interface ShangpinleixingService extends IService<ShangpinleixingEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ShangpinleixingVO> selectListVO(QueryWrapper<ShangpinleixingEntity> wrapper);
   	
   	ShangpinleixingVO selectVO(@Param("ew") QueryWrapper<ShangpinleixingEntity> wrapper);
   	
   	List<ShangpinleixingView> selectListView(QueryWrapper<ShangpinleixingEntity> wrapper);
   	
   	ShangpinleixingView selectView(@Param("ew") QueryWrapper<ShangpinleixingEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<ShangpinleixingEntity> wrapper);

   	

}

