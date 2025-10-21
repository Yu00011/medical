package com.guihang.medicalbackend.controller;

import com.guihang.medicalbackend.commons.JSONResult;
import com.guihang.medicalbackend.dto.DrugDTO;
import com.guihang.medicalbackend.service.DrugService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * @author Yu
 * * @date 2025/10/20 16:40
 */
@RestController
@RequestMapping("/drg")
@Tag(name = "药品模块", description = "这个是药品操作接口")
public class DrugController {
    @Autowired
    private DrugService drugService;

    @GetMapping("/getAllDrug")
    @Operation(summary = "获取所有药品信息", description = "获取所有药品信息的接口")
    public JSONResult getAllDrug(@RequestParam(name = "keyword", required = false) String keyword,
                                 @RequestParam(name = "currentPage", defaultValue = "1", required = false) Integer currentPage,
                                 @RequestParam(name = "pageSize", defaultValue = "10", required = false) Integer pageSize) {
        return drugService.getAllDrug(keyword, currentPage, pageSize);
    }

    @PostMapping("/addDrug")
    @Operation(summary = "添加药品信息", description = "添加药品信息的接口")
    public JSONResult addDrug(@RequestBody DrugDTO drugDTO) {
        return drugService.addDrug(drugDTO);
    }

    @PostMapping("/updateDrug")
    @Operation(summary = "修改药品信息", description = "修改药品信息的接口")
    public JSONResult updateDrug(@RequestBody DrugDTO drugDTO) {
        return drugService.updateDrug(drugDTO);
    }

    @DeleteMapping("/deleteDrug/{drugId}")
    @Operation(summary = "删除药品信息", description = "删除药品信息的接口")
    public JSONResult deleteDrug(@PathVariable(name = "drugId") Long drugId) {
        return drugService.deleteDrug(drugId);
    }

}
