package com.dao;

import com.entity.DiscussshipindianboEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.DiscussshipindianboVO;
import com.entity.view.DiscussshipindianboView;


/**
 * 视频点播评论表
 * 
 * @author 
 * @email 
 * @date 2025-04-21 10:29:18
 */
public interface DiscussshipindianboDao extends BaseMapper<DiscussshipindianboEntity> {
	
	List<DiscussshipindianboVO> selectListVO(@Param("ew") Wrapper<DiscussshipindianboEntity> wrapper);
	
	DiscussshipindianboVO selectVO(@Param("ew") Wrapper<DiscussshipindianboEntity> wrapper);
	
	List<DiscussshipindianboView> selectListView(@Param("ew") Wrapper<DiscussshipindianboEntity> wrapper);

	List<DiscussshipindianboView> selectListView(Pagination page,@Param("ew") Wrapper<DiscussshipindianboEntity> wrapper);

	
	DiscussshipindianboView selectView(@Param("ew") Wrapper<DiscussshipindianboEntity> wrapper);
	

}
