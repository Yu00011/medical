package com.guihang.medicalbackend.dto;

import com.guihang.medicalbackend.pojo.BasePojo;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @author Yu
 * * @date 2025/10/20 12:15
 */
@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
@Accessors(chain = true)
public class DrugDTO extends BasePojo {
    private Long drugId; // 药品id
    private String drugName; // 药品名称
    private String drugInfo; // 药品成分信息
    private String drugEffect; // 药品功能
    private String drugImg; //  图片
    private String publisher; // 发布者
    private List<Long> saleIds; // 售货点id
    private List<SaleDTO> sales; // 售货点信息
}
