package com.parking.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.parking.dao.BusinessDataMapper;
import com.parking.dto.BusinessDataDTO;
import com.parking.entity.BusinessData;
import com.parking.service.DataService;
import com.parking.vo.ResultVO;
import com.parking.vo.PageVO;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DataServiceImpl implements DataService {

    @Autowired
    private BusinessDataMapper businessDataMapper;

    @Override
    public ResultVO<PageVO<?>> getDataList(int page, int size, String keyword) {
        QueryWrapper<BusinessData> wrapper = new QueryWrapper<>();
        if (keyword != null && !keyword.isEmpty()) {
            wrapper.like("data_name", keyword);
        }

        IPage<BusinessData> iPage = new Page<>(page, size);
        IPage<BusinessData> result = businessDataMapper.selectPage(iPage, wrapper);

        PageVO<BusinessData> pageVO = new PageVO<>(result.getRecords(), result.getTotal(), page, size);
        return ResultVO.success(pageVO);
    }

    @Override
    public ResultVO<?> addData(BusinessDataDTO dataDTO, Long userId) {
        BusinessData data = new BusinessData();
        BeanUtils.copyProperties(dataDTO, data);
        data.setCreateUserId(userId);
        data.setStatus(1);
        businessDataMapper.insert(data);
        return ResultVO.success(data.getId());
    }

    @Override
    public ResultVO<?> updateData(Long id, BusinessDataDTO dataDTO, Long userId) {
        BusinessData data = businessDataMapper.selectById(id);
        if (data == null) {
            return ResultVO.fail(404, "数据不存在");
        }

        BeanUtils.copyProperties(dataDTO, data);
        businessDataMapper.updateById(data);
        return ResultVO.success(null);
    }

    @Override
    public ResultVO<?> deleteData(Long id, Long userId) {
        BusinessData data = businessDataMapper.selectById(id);
        if (data == null) {
            return ResultVO.fail(404, "数据不存在");
        }

        businessDataMapper.deleteById(id);
        return ResultVO.success(null);
    }
}