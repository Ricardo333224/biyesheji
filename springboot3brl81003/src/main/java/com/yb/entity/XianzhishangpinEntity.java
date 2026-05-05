package com.yb.entity;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import lombok.*;
import org.springframework.beans.BeanUtils;
import com.baomidou.mybatisplus.annotation.*;
import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;


/**
 * 闲置商品
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2026-03-30 15:37:43
 */
@TableName("xianzhishangpin")
@Data
public class XianzhishangpinEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public XianzhishangpinEntity() {
		
	}
	
	public XianzhishangpinEntity(T t) {
		try {
			BeanUtils.copyProperties(t,this);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	
	/**
	 * 主键id
	 */
    @TableId(type = IdType.AUTO)
	private Long id;
	/**
	 * 商品名称
	 */
	private String shangpinmingcheng;
	
	/**
	 * 商品类型
	 */
	private String shangpinleixing;
	
	/**
	 * 规格
	 */
	private String guige;
	
	/**
	 * 成色
	 */
	private String chengse;
	
	/**
	 * 商品介绍
	 */
	private String shangpinjieshao;
	
	/**
	 * 商品图片
	 */
	private String shangpintupian;
	
	/**
	 * 销量
	 */
	private Integer sales;
	
	/**
	 * 卖家学号
	 */
	private String xuehao;
	
	/**
	 * 卖家电话
	 */
	private String shoujihao;
	
	/**
	 * 单限
	 */
	private Integer onelimittimes;
	
	/**
	 * 库存
	 */
	private Integer alllimittimes;
	
	/**
	 * 价格
	 */
	private Double price;
	
	/**
	 * 是否审核
	 */
	private String sfsh;
	
	/**
	 * 审核回复
	 */
	private String shhf;
	
	/**
	 * 赞
	 */
	private Integer thumbsupnum;
	
	/**
	 * 踩
	 */
	private Integer crazilynum;
	
	/**
	 * 最近点击时间
	 */
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date clicktime;
	
	/**
	 * 点击次数
	 */
	private Integer clicknum;
	
	/**
	 * 评论数
	 */
	private Integer discussnum;
	
	/**
	 * 是否上架(1:上架，0:下架)
	 */
	private Integer onshelves;
	
	/**
	 * 收藏数
	 */
	private Integer storeupnum;
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

}
