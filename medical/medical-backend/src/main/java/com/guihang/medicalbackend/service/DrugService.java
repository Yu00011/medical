package com.guihang.medicalbackend.service;

import com.guihang.medicalbackend.commons.JSONResult;
import com.guihang.medicalbackend.dto.DrugDTO;

/**
 * @author Yu
 * * @date 2025/10/20 11:42
 */
public interface DrugService {
    /**
     * 获取所有的药品信息
     * @param keyword     模糊查询关键字
     * @param currentPage 当前页
     * @param pageSize    每页显示的条数
     * @return JSONResult
     */
    JSONResult getAllDrug(String keyword, Integer currentPage, Integer pageSize);

    /**
     * 添加药品信息
     * @param drugDTO 添加的药品信息
     * @return JSONResult
     */
    JSONResult addDrug(DrugDTO drugDTO);

    /**
     * 修改药品信息
     * @param drugDTO 修改的药品信息
     * @return JSONResult
     */
    JSONResult updateDrug(DrugDTO drugDTO);

    /**
     * 删除药品信息
     * @param drugId 删除的药品id
     * @return JSONResult
     */
    JSONResult deleteDrug(Long drugId);
}
