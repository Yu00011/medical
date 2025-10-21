package com.guihang.medicalbackend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.guihang.medicalbackend.dto.CityDTO;
import com.guihang.medicalbackend.pojo.City;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface CityMapper extends BaseMapper<City> {
    // 查询所有的城市信息
    Page<City> getAllCity(Page<City> page, @Param("name") String name);

    // 根据id获取城市信息
    CityDTO getCityById(@Param("cityId") Integer cityId);

    // 检查城市是否存在
    Integer checkCityExist(@Param("cityNumber") Integer cityNumber);
}
