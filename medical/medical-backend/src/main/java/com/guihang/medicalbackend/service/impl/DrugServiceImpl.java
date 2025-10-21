package com.guihang.medicalbackend.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.guihang.medicalbackend.commons.JSONResult;
import com.guihang.medicalbackend.dto.DrugDTO;
import com.guihang.medicalbackend.mapper.DrugMapper;
import com.guihang.medicalbackend.pojo.Drug;
import com.guihang.medicalbackend.service.DrugService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;

/**
 * @author Yu
 * * @date 2025/10/20 16:27
 */
@Service
public class DrugServiceImpl implements DrugService {
    @Autowired
    private DrugMapper drugMapper;

    @Override
    public JSONResult getAllDrug(String keyword, Integer currentPage, Integer pageSize) {
        try {
            // 参数验证
            if (currentPage < 1) {
                return new JSONResult(400, "页码不能小于1", null);
            }
            Page<Drug> page = new Page<>(currentPage, pageSize);
            Page<Drug> allDrug = drugMapper.getAllDrug(page, keyword);
            if (allDrug.getRecords().isEmpty()) {
                return new JSONResult(200, "未找到匹配的药品数据", allDrug);
            }
            return new JSONResult(200, "查询成功", allDrug);
        } catch (Exception e) {
            return new JSONResult(500, "系统繁忙，请稍后重试", null);
        }
    }

    @Override
    public JSONResult addDrug(DrugDTO drugDTO) {
        try {
            if (drugDTO.getDrugName() == null || drugDTO.getDrugName().isEmpty()) {
                return new JSONResult(400, "药品名称不能为空", null);
            }
            if (drugDTO.getDrugInfo() == null || drugDTO.getDrugInfo().isEmpty()) {
                return new JSONResult(400, "药品信息不能为空", null);
            }
            if (drugDTO.getDrugEffect() == null || drugDTO.getDrugEffect().isEmpty()) {
                return new JSONResult(400, "药品功能不能为空", null);
            }
            Drug drug = new Drug();
            BeanUtils.copyProperties(drugDTO, drug);

//            String imageUrl = fileUploadUtil.uploadFile(drugDTO.getDrugImageFile());
//            drug.setDrugImg(imageUrl); // 设置图片URL

            drug.setCreateTime(new Date());
            drug.setUpdateTime(new Date());

            int row = drugMapper.insert(drug);
            if (row != 1) {
                return new JSONResult(500, "添加失败", null);
            }
            int i = drugMapper.addDrugSale(drug.getDrugId(), drugDTO.getSaleIds());
            return new JSONResult(200, "添加成功", null);
        } catch (Exception e) {
            return new JSONResult(500, "系统繁忙，请稍后重试", null);
        }
    }

    @Override
    public JSONResult updateDrug(DrugDTO drugDTO) {
        try {
            if (drugDTO.getDrugId() == null || drugDTO.getDrugId() <= 0) {
                return new JSONResult(400, "药品id不能为空", null);
            }
            if (drugDTO.getDrugName() == null || drugDTO.getDrugName().isEmpty()) {
                return new JSONResult(400, "药品名称不能为空", null);
            }
            if (drugDTO.getDrugInfo() == null || drugDTO.getDrugInfo().isEmpty()) {
                return new JSONResult(400, "药品信息不能为空", null);
            }
            if (drugDTO.getDrugEffect() == null || drugDTO.getDrugEffect().isEmpty()) {
                return new JSONResult(400, "药品功能不能为空", null);
            }
            Drug drug = new Drug();
            BeanUtils.copyProperties(drugDTO, drug);
            drug.setUpdateTime(new Date());
            int row = drugMapper.updateById(drug);
            if (row != 1) {
                return new JSONResult(500, "更新失败", null);
            }
            // 删除关联关系
            drugMapper.deleteDrugSale(drug.getDrugId());
            // 重新添加关联关系
            int i = drugMapper.addDrugSale(drug.getDrugId(), drugDTO.getSaleIds());
            if (i != drugDTO.getSaleIds().size()) {
                return new JSONResult(500, "添加药品关联关系失败", null);
            }
            return new JSONResult(200, "更新成功", null);
        } catch (Exception e) {
            return new JSONResult(500, "系统繁忙，请稍后重试", null);
        }
    }

    @Override
    public JSONResult deleteDrug(Long drugId) {
        try {
            if (drugId == null) {
                return new JSONResult(400, "药品id不能为空", null);
            }
            int i = drugMapper.deleteById(drugId);
            if (i != 1) {
                return new JSONResult(500, "删除失败", null);
            }
            drugMapper.deleteDrugSale(drugId);
            return new JSONResult(200, "删除成功");
        } catch (Exception e) {
            return new JSONResult(500, "系统繁忙，请稍后重试", null);
        }
    }

}
