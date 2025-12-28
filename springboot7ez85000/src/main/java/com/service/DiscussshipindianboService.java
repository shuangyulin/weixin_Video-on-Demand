package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.DiscussshipindianboEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.DiscussshipindianboVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.DiscussshipindianboView;


/**
 * 视频点播评论表
 *
 * @author 
 * @email 
 * @date 2025-04-21 10:29:18
 */
public interface DiscussshipindianboService extends IService<DiscussshipindianboEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiscussshipindianboVO> selectListVO(Wrapper<DiscussshipindianboEntity> wrapper);
   	
   	DiscussshipindianboVO selectVO(@Param("ew") Wrapper<DiscussshipindianboEntity> wrapper);
   	
   	List<DiscussshipindianboView> selectListView(Wrapper<DiscussshipindianboEntity> wrapper);
   	
   	DiscussshipindianboView selectView(@Param("ew") Wrapper<DiscussshipindianboEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<DiscussshipindianboEntity> wrapper);

   	

}

