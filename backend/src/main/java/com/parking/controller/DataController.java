package com.parking.controller;

import com.parking.dto.BusinessDataDTO;
import com.parking.service.DataService;
import com.parking.vo.ResultVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/data")
public class DataController {

    @Autowired
    private DataService dataService;

    @GetMapping("/list")
    public ResultVO<?> getDataList(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String keyword) {
        return dataService.getDataList(page, size, keyword);
    }

    @PostMapping("/add")
    public ResultVO<?> addData(@RequestBody BusinessDataDTO dataDTO, @RequestAttribute("userId") Long userId) {
        return dataService.addData(dataDTO, userId);
    }

    @PutMapping("/edit/{id}")
    public ResultVO<?> updateData(@PathVariable Long id, @RequestBody BusinessDataDTO dataDTO, @RequestAttribute("userId") Long userId) {
        return dataService.updateData(id, dataDTO, userId);
    }

    @DeleteMapping("/delete/{id}")
    public ResultVO<?> deleteData(@PathVariable Long id, @RequestAttribute("userId") Long userId) {
        return dataService.deleteData(id, userId);
    }
}
