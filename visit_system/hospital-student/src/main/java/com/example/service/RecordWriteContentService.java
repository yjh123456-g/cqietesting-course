package com.example.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.dto.recordContentDto.AddUpdateContentDto;
import com.example.dto.recordContentDto.BatchAddOrUpdateContentDto;
import com.example.dto.recordContentDto.RecordWriteContentDto;
import com.example.jwt.ThreadUserDto;
import com.example.pojo.RecordWriteContent;

import java.util.List;

/**
 * <p>
 * 患者填写内容表 服务类
 * </p>
 *
 * @author cyl
 * @since 2023年02月12日
 */
public interface RecordWriteContentService extends IService<RecordWriteContent> {
    /**
     * 患者填写问题（新增）
     */
    public void addUpdateContent(AddUpdateContentDto dto, ThreadUserDto userDto);
}
