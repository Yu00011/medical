package com.guihang.medicalbackend.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.guihang.medicalbackend.commons.JSONResult;
import com.guihang.medicalbackend.mapper.SaleMapper;
import com.guihang.medicalbackend.pojo.Sale;
import com.guihang.medicalbackend.service.SaleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class SaleServiceImpl implements SaleService {
    @Autowired
    SaleMapper saleMapper;

    @Override
    public JSONResult getSaleAllService(String keyword, Integer currentPage, Integer pageSize) {
        QueryWrapper<Sale> wrapper = new QueryWrapper<>();
        // 模糊查询
        if (keyword != null && !keyword.trim().isEmpty()) {
            wrapper.like("sale_name", keyword.trim());
        }
        // 添加排序条件（按创建时间倒序）
        wrapper.orderByDesc("create_time");

        if (currentPage != null && pageSize != null && currentPage > 0 && pageSize > 0) {
            // 分页查询
            Page<Sale> page = new Page<>(currentPage, pageSize);
            Page<Sale> result = saleMapper.selectPage(page, wrapper);
            if (result.getRecords().isEmpty()) {
                return new JSONResult(201, "药店信息数据不存在", null);
            }
            return new JSONResult(200, "查询成功", result);
        } else {
            // 不分页查询（返回所有数据）
            List<Sale> saleList = saleMapper.selectList(wrapper);
            if (saleList.isEmpty()) {
                return new JSONResult(201, "药店信息数据不存在");
            }
            return new JSONResult(200, "查询成功", saleList);
        }
    }

    /*添加一个药店信息*/
    @Override
    public JSONResult saveSaleService(Sale sale) {
        if (sale == null) {
            return new JSONResult(201, "添加时数据不能为空");
        }
        if ("".equals(sale.getSaleName()) || sale.getSaleName() == null) {
            return new JSONResult(202, "添加时药店名称必填");
        }
        if ("".equals(sale.getSalePhone()) || sale.getSalePhone() == null) {
            return new JSONResult(203, "添加时药店联系方式必填");
        }
        sale.setCreateTime(new Date());
        sale.setUpdateTime(new Date());
        int row = saleMapper.insert(sale);
        if (row != 1) {
            return new JSONResult(204, "添加数据失败");
        }
        return new JSONResult(200, "添加成功");
    }

    /*根据id删除药店信息*/
    @Override
    public JSONResult deleteSaleByIdService(Long id) {
        if (id == null) {
            return new JSONResult(201, "没有指定删除的数据");
        }
        // 删除
        int row = saleMapper.deleteById(id);
        if (row != 1) {
            return new JSONResult(202, "删除失败稍后重试");
        }
        return new JSONResult(200, "删除成功");
    }

    /*根据id更新药店数据*/
    @Override
    public JSONResult updateSaleByIdService(Sale sale) {
        if (sale == null || sale.getSaleId() == null || sale.getSaleId() <= 0) {
            return new JSONResult(201, "无效的公司ID");
        }
        sale.setUpdateTime(new Date());
        int i = saleMapper.updateById(sale);
        if (i == 1) {
            return new JSONResult(200, "更新成功");
        }
        return new JSONResult(202, "更新失败");
    }

}