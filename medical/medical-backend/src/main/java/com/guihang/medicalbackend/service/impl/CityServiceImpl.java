package com.guihang.medicalbackend.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.guihang.medicalbackend.commons.JSONResult;
import com.guihang.medicalbackend.dto.CityDTO;
import com.guihang.medicalbackend.mapper.CityMapper;
import com.guihang.medicalbackend.pojo.City;
import com.guihang.medicalbackend.service.CityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class CityServiceImpl implements CityService {

    @Autowired
    private CityMapper cityMapper;

    @Override
    public JSONResult getAllCity(String name, Integer currentPage, Integer pageSize) {
        try {
            // 参数验证
            if (currentPage < 1) {
                return new JSONResult(400, "页码不能小于1", null);
            }
            Page<City> page = new Page<>(currentPage, pageSize);
            Page<City> allCity = cityMapper.getAllCity(page, name);
            if (allCity.getRecords().isEmpty()) {
                return new JSONResult(200, "未找到匹配的城市数据", allCity);
            }
            return new JSONResult(200, "查询成功", allCity);
        } catch (Exception e) {
            return new JSONResult(500, "系统繁忙，请稍后重试", null);
        }
    }

    @Override
    public JSONResult getCityById(Integer cityId) {
        try {
            // 参数验证
            if (cityId == null) {
                return new JSONResult(400, "城市id不能为空", null);
            }
            CityDTO cityDTO = cityMapper.getCityById(cityId);
            // 检查查询结果
            if (cityDTO == null) {
                return new JSONResult(404, "未找到该城市信息", null);
            }
            return new JSONResult(200, "查询成功", cityDTO);
        } catch (Exception e) {
            return new JSONResult(500, "系统繁忙，请稍后重试", null);
        }
    }

    @Override
    public JSONResult addCity(City city) {
        try {
            if (city.getCityNumber() == null) {
                return new JSONResult(400, "城市编号不能为空", null);
            }
            if (cityMapper.checkCityExist(city.getCityNumber()) > 0) {
                return new JSONResult(400, "城市已经存在", null);
            }
            city.setUpdateTime(new Date());
            city.setCreateTime(new Date());
            int row = cityMapper.insert(city);
            if (row != 1) {
                return new JSONResult(500, "添加失败", null);
            }
            return new JSONResult(200, "添加成功");
        } catch (Exception e) {
            return new JSONResult(500, "系统繁忙，请稍后重试", null);
        }
    }

    @Override
    public JSONResult deleteCity(Integer cityId) {
        try {
            if (cityId == null) {
                return new JSONResult(400, "城市id不能为空", null);
            }
            int row = cityMapper.deleteById(cityId);
            if (row != 1) {
                return new JSONResult(500, "删除失败", null);
            }
            return new JSONResult(200, "删除成功");
        } catch (Exception e) {
            return new JSONResult(500, "系统繁忙，请稍后重试", null);
        }
    }

}
