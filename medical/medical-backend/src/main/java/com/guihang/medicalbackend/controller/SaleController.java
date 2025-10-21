package com.guihang.medicalbackend.controller;

import com.guihang.medicalbackend.commons.JSONResult;
import com.guihang.medicalbackend.pojo.Sale;
import com.guihang.medicalbackend.service.SaleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/sale")
@Tag(name = "销售模块", description = "药店管理功能")
@CrossOrigin
public class SaleController {
    @Autowired
    private SaleService saleService;

    @GetMapping("/getSaleAll")
    @Operation(summary = "获取药店列表", description = "获取药店信息，支持按药店名称模糊查询和分页")
    public JSONResult getSaleAll(
            @RequestParam(value = "keyword", required = false) String keyword,
            @RequestParam(value = "currentPage", defaultValue = "1") Integer currentPage,
            @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize) {
        return saleService.getSaleAllService(keyword, currentPage, pageSize);
    }

    @PostMapping("/saveSale")
    @Operation(summary = "增加药店", description = "新增药店信息")
    public JSONResult saveSale(@RequestBody Sale sale) {
        JSONResult result = saleService.saveSaleService(sale);
        return result;
    }

    @DeleteMapping("/deleteSale/{saleId}")
    @Operation(summary = "删除药店", description = "根据id进行删除")
    public JSONResult deleteSale(@PathVariable("saleId") Long saleId) {
        return saleService.deleteSaleByIdService(saleId);
    }


    @PostMapping("/updateSaleById")
    @Operation(summary = "修改药店名", description = "根据id进行修改药店信息")
    public JSONResult updateSaleById(@RequestBody Sale sale) {
        JSONResult result = saleService.updateSaleByIdService(sale);
        return result;
    }
}