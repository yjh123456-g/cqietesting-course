package com.example.dto.baseNurseDto;

import lombok.Data;

/**
 * @author chenyulong
 * @description
 * @date 2023/4/27 10:13
 */
@Data
public class QrCodeDto {

    private Integer nurseUserId;

    private String md5;

    private String nurseName;

    private Integer hospitalId;
}
