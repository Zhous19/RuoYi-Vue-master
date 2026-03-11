package com.ruoyi.system.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.HandcraftWorkMapper;
import com.ruoyi.system.domain.HandcraftWork;
import com.ruoyi.system.service.IHandcraftWorkService;

/**
 * 作品档案Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-02-03
 */
@Service
public class HandcraftWorkServiceImpl implements IHandcraftWorkService 
{
    @Autowired
    private HandcraftWorkMapper handcraftWorkMapper;

    /**
     * 查询作品档案
     * 
     * @param id 作品档案主键
     * @return 作品档案
     */
    @Override
    public HandcraftWork selectHandcraftWorkById(Long id)
    {
        return handcraftWorkMapper.selectHandcraftWorkById(id);
    }

    /**
     * 查询作品档案列表
     * 
     * @param handcraftWork 作品档案
     * @return 作品档案
     */
    @Override
    public List<HandcraftWork> selectHandcraftWorkList(HandcraftWork handcraftWork)
    {
        return handcraftWorkMapper.selectHandcraftWorkList(handcraftWork);
    }

    /**
     * 新增作品档案
     * 
     * @param handcraftWork 作品档案
     * @return 结果
     */
    @Override
    public int insertHandcraftWork(HandcraftWork handcraftWork)
    {
        handcraftWork.setCreateTime(DateUtils.getNowDate());
        return handcraftWorkMapper.insertHandcraftWork(handcraftWork);
    }

    /**
     * 修改作品档案
     * 
     * @param handcraftWork 作品档案
     * @return 结果
     */
    @Override
    public int updateHandcraftWork(HandcraftWork handcraftWork)
    {
        handcraftWork.setUpdateTime(DateUtils.getNowDate());
        return handcraftWorkMapper.updateHandcraftWork(handcraftWork);
    }

    /**
     * 批量删除作品档案
     * 
     * @param ids 需要删除的作品档案主键
     * @return 结果
     */
    @Override
    public int deleteHandcraftWorkByIds(Long[] ids)
    {
        return handcraftWorkMapper.deleteHandcraftWorkByIds(ids);
    }

    /**
     * 删除作品档案信息
     * 
     * @param id 作品档案主键
     * @return 结果
     */
    @Override
    public int deleteHandcraftWorkById(Long id)
    {
        return handcraftWorkMapper.deleteHandcraftWorkById(id);
    }
}
