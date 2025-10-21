package com.guihang.medicalbackend.dto;

import com.guihang.medicalbackend.pojo.BasePojo;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
@Accessors(chain = true)
public class CityDTO extends BasePojo {
    private Integer cityId; // 城市id
    private Integer cityNumber; //  城市编号
    private String province; // 省份
    private String city; // 市
}
