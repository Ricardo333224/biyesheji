package com.yb.entity.view;

import com.yb.entity.XianzhishangpinEntity;

import com.baomidou.mybatisplus.annotation.TableName;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeansException;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.yb.utils.EncryptUtil;
 

/**
 * 闲置商品
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2026-03-30 15:37:43
 */
@TableName("xianzhishangpin")
public class XianzhishangpinView  extends XianzhishangpinEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public XianzhishangpinView(){
	}
 
 	public XianzhishangpinView(XianzhishangpinEntity xianzhishangpinEntity){
 	try {
			BeanUtils.copyProperties(xianzhishangpinEntity,this);
		} catch (BeansException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
