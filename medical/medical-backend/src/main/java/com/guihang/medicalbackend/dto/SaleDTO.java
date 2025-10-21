package com.guihang.medicalbackend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * @author Yu
 * * @date 2025/10/20 22:24
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Accessors(chain = true)
public class SaleDTO implements Serializable {
    private Long saleId;
    private String saleName;
}
