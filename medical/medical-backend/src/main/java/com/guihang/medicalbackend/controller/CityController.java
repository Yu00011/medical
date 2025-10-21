package com.guihang.medicalbackend.controller;

import com.guihang.medicalbackend.commons.JSONResult;
import com.guihang.medicalbackend.pojo.City;
import com.guihang.medicalbackend.service.CityService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/city")
@Tag(name = "城市模块", description = "这个是城市操作接口")
public class CityController {
    @Autowired
    private CityService cityService;

    @GetMapping("/getAllCity")
    @Operation(summary = "获取所有城市信息", description = "获取所有城市信息的接口")
    public JSONResult getAllCity(@RequestParam(name = "name", required = false) String name,
                                 @RequestParam(name = "currentPage", defaultValue = "1", required = false) Integer currentPage,
                                 @RequestParam(name = "pageSize", defaultValue = "10", required = false) Integer pageSize) {
        return cityService.getAllCity(name, currentPage, pageSize);
    }

    @GetMapping("/getCityById/{cityId}")
    @Operation(summary = "获取城市信息", description = "获取城市信息的接口")
    public JSONResult getCityById(@PathVariable(name = "cityId", required = true) Integer cityId) {
        return cityService.getCityById(cityId);
    }

    @PostMapping("/addCity")
    @Operation(summary = "添加城市信息", description = "添加城市信息的接口")
    public JSONResult addCity(@RequestBody City city) {
        return cityService.addCity(city);
    }

    @DeleteMapping("/deleteCity/{cityId}")
    @Operation(summary = "删除城市信息", description = "删除城市信息的接口")
    public JSONResult deleteCity(@PathVariable(name = "cityId", required = true) Integer cityId) {
        return cityService.deleteCity(cityId);
    }
}
