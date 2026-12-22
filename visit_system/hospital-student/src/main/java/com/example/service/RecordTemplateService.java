package com.example.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.dto.base.RequestPageBase;
import com.example.dto.recordTemplateDto.AddOrUpdateTemplateDto;
import com.example.dto.recordTemplateDto.QueryTemplateByPageDto;
import com.example.dto.recordTemplateDto.RecordTemplateDto;
import com.example.dto.recordTemplateDto.TemplateDto;
import com.example.jwt.ThreadUserDto;
import com.example.pojo.RecordTemplate;

import java.math.BigInteger;

/**
 * <p>
 * 随访记录和问题关联表 服务类
 * </p>
 *
 * @author cyl
 * @since 2023年02月13日
 */
public interface RecordTemplateService extends IService<RecordTemplate> {
    /**
     * 创建模板接口
     */
    Long addTemplate(AddOrUpdateTemplateDto addOrUpdateTemplateDto);

    /**
     * 删除模板接口
     */
    void deleteTemplate(BigInteger id, ThreadUserDto userDto);

    /**
     * 修改问卷接口
     */
    void updateTemplate(AddOrUpdateTemplateDto addOrUpdateTemplateDto);

    /**
     * 根据当前登录用户分页查看问卷
     */
    Page<RecordTemplateDto> queryTemplateByPage(QueryTemplateByPageDto dto);

    /**
     * 根据问卷id查询出该问卷的全部信息（问题+选项）
     */
    TemplateDto queryTemplateById(Long id);


    void updateTemplateStatus(Long id);
}
