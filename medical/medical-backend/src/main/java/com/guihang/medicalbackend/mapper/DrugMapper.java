package com.guihang.medicalbackend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.guihang.medicalbackend.pojo.Drug;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author Yu
 * * @date 2025/10/20 11:41
 */
@Mapper
public interface DrugMapper extends BaseMapper<Drug> {
    // 获取所有的药品信息
    Page<Drug> getAllDrug(Page<Drug> page, @Param("keyword") String keyword);

    // 添加药品的售货点信息
    int addDrugSale(@Param("drugId") Long drugId, @Param("saleIds") List<Long> saleIds);

    // 删除药品的售货点信息
    void deleteDrugSale(@Param("drugId") Long drugId);
}
