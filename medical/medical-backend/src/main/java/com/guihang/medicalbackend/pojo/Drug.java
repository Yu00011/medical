package com.guihang.medicalbackend.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * @author Yu
 * * @date 2025/10/20 11:35
 */
@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
@Accessors(chain = true)
@TableName("drug")
public class Drug extends BasePojo {
    @TableId(type = IdType.AUTO)
    private Long drugId; // 药品id
    private String drugName; // 药品名称
    private String drugInfo; // 药品信息
    private String drugEffect; // 药品功效
    private String drugImg; //  药品图片
    private String publisher; // 发布者
}
