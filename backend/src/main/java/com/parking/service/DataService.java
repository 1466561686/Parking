package com.parking.service;

import com.parking.dto.BusinessDataDTO;
import com.parking.vo.ResultVO;
import com.parking.vo.PageVO;

public interface DataService {
    ResultVO<PageVO<?>> getDataList(int page, int size, String keyword);
    ResultVO<?> addData(BusinessDataDTO dataDTO, Long userId);
    ResultVO<?> updateData(Long id, BusinessDataDTO dataDTO, Long userId);
    ResultVO<?> deleteData(Long id, Long userId);
}
