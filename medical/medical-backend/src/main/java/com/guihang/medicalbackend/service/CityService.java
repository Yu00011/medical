package com.guihang.medicalbackend.service;

import com.guihang.medicalbackend.commons.JSONResult;
import com.guihang.medicalbackend.pojo.City;

public interface CityService {
    /**
     * 获取所有的城市信息
     * @param name        模糊查询
     * @param currentPage 当前页码
     * @param pageSize    每页显示的记录数
     * @return JSONResult
     */
    JSONResult getAllCity(String name, Integer currentPage, Integer pageSize);

    /**
     * 根据id获取城市信息
     * @param cityId 城市id
     * @return JSONResult
     */
    JSONResult getCityById(Integer cityId);


    /**
     * 添加城市信息
     * @param city 城市信息
     * @return JSONResult
     */
    JSONResult addCity(City city);


    /**
     * 删除城市信息
     * @param cityId 城市id
     * @return JSONResult
     */
    JSONResult deleteCity(Integer cityId);
}
