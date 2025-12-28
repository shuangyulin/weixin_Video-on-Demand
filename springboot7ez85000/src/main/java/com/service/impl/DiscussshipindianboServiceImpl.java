package com.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.utils.PageUtils;
import com.utils.Query;


import com.dao.DiscussshipindianboDao;
import com.entity.DiscussshipindianboEntity;
import com.service.DiscussshipindianboService;
import com.entity.vo.DiscussshipindianboVO;
import com.entity.view.DiscussshipindianboView;

@Service("discussshipindianboService")
public class DiscussshipindianboServiceImpl extends ServiceImpl<DiscussshipindianboDao, DiscussshipindianboEntity> implements DiscussshipindianboService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DiscussshipindianboEntity> page = this.selectPage(
                new Query<DiscussshipindianboEntity>(params).getPage(),
                new EntityWrapper<DiscussshipindianboEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<DiscussshipindianboEntity> wrapper) {
		  Page<DiscussshipindianboView> page =new Query<DiscussshipindianboView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<DiscussshipindianboVO> selectListVO(Wrapper<DiscussshipindianboEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public DiscussshipindianboVO selectVO(Wrapper<DiscussshipindianboEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<DiscussshipindianboView> selectListView(Wrapper<DiscussshipindianboEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DiscussshipindianboView selectView(Wrapper<DiscussshipindianboEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
