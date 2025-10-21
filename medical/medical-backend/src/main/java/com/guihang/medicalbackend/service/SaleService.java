package com.guihang.medicalbackend.service;

import com.guihang.medicalbackend.commons.JSONResult;
import com.guihang.medicalbackend.pojo.Sale;

public interface SaleService {
    /*获取药店信息，支持模糊查询和分页*/
    JSONResult getSaleAllService(String keyword, Integer currentPage, Integer pageSize);

    /*添加一个药店信息*/
    JSONResult saveSaleService(Sale sale);

    /*根据id删除药店信息*/
    JSONResult deleteSaleByIdService(Long id);

    /*根据id更新药店数据*/
    JSONResult updateSaleByIdService(Sale sale);
}
