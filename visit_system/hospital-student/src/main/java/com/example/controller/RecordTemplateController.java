package com.example.controller;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.dto.base.PageResult;
import com.example.dto.base.ResultBase;
import com.example.dto.recordTemplateDto.AddOrUpdateTemplateDto;
import com.example.dto.recordTemplateDto.QueryTemplateByPageDto;
import com.example.dto.recordTemplateDto.RecordTemplateDto;
import com.example.dto.recordTemplateDto.TemplateDto;
import com.example.exception.BizAssertUtils;
import com.example.jwt.ThreadLocalTokenContextHolder;
import com.example.jwt.ThreadUserDto;
import com.example.service.RecordTemplateService;
import com.example.service.common.UserCheckUtil;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.math.BigInteger;
import java.util.HashMap;
import java.util.Map;

/**
 * <p>
 * 随访记录和问题关联表 前端控制器
 * </p>
 *
 * @author cyl
 * @since 2023年02月13日
 */
@RestController
@RequestMapping("/recordTemplate")
public class RecordTemplateController {

    @Autowired
    RecordTemplateService recordTemplateService;

    /**
     * 创建问卷模板
     */
    @PostMapping("/addTemplate")
    @ApiOperation("创建问卷接口")
    public ResultBase<Map<String, Long>> addTemplate(@RequestBody @Valid AddOrUpdateTemplateDto addOrUpdateTemplateDto) {
        //当前登录护士
        ThreadUserDto userDto = UserCheckUtil.isAdminOrNurse(ThreadLocalTokenContextHolder.getUserDto());
        addOrUpdateTemplateDto.setNurseId(userDto.getUserId());
        Long recordTemplateId = recordTemplateService.addTemplate(addOrUpdateTemplateDto);
        Map<String, Long> map = new HashMap<>();
        map.put("templateId", recordTemplateId);
        return ResultBase.successData(map);
    }

    /**
     * 修改问卷接口
     */
    @PutMapping("/updateTemplate")
    @ApiOperation("修改问卷接口")
    public ResultBase<Void> updateTemplate(@RequestBody @Validated AddOrUpdateTemplateDto addOrUpdateTemplateDto) {
        BizAssertUtils.notNull(addOrUpdateTemplateDto.getId(), "修改需要id");
        //校验当前登录用户权限
        ThreadUserDto userDto = UserCheckUtil.isAdminOrNurse(ThreadLocalTokenContextHolder.getUserDto());
        addOrUpdateTemplateDto.setNurseId(userDto.getUserId());

        recordTemplateService.updateTemplate(addOrUpdateTemplateDto);
        return ResultBase.success("修改成功");
    }


    /**
     * 删除问卷接口
     */
    @DeleteMapping("/deleteTemplate/{id}")
    @ApiOperation("删除问卷接口")
    public ResultBase<Void> deleteTemplate(@ApiParam("问卷的id") @PathVariable("id") BigInteger id) {
        ThreadUserDto userDto = UserCheckUtil.isAdminOrNurse(ThreadLocalTokenContextHolder.getUserDto());
        recordTemplateService.deleteTemplate(id, userDto);
        return ResultBase.success("删除成功");
    }

    /**
     * 按照当前登录用户分页查看问卷基本信息
     */
    @PostMapping("/queryTemplateByPage")
    @ApiOperation("按照当前登录用户分页查看问卷基本信息")
    public PageResult<RecordTemplateDto> queryTemplateByPage(@RequestBody @Validated QueryTemplateByPageDto dto) {
        ThreadUserDto userDto = UserCheckUtil.isAdminOrNurse(ThreadLocalTokenContextHolder.getUserDto());
        dto.setNurseId(userDto.getUserId());
        Page<RecordTemplateDto> recordTemplateDtoPage = recordTemplateService.queryTemplateByPage(dto);
        return PageResult.from(recordTemplateDtoPage);
    }

    /**
     * 根据问卷id查询出该问卷的全部信息（问题+选项）
     */
    @PostMapping("/queryTemplateById/{id}")
    @ApiOperation("根据问卷id查询出该问卷的全部信息（问题+选项）")
    public ResultBase<TemplateDto> queryTemplateById(@ApiParam("问卷的id") @PathVariable("id") Long id) {
        TemplateDto templateDto = recordTemplateService.queryTemplateById(id);
        return ResultBase.successData(templateDto);
    }

    /**
     * 根据问卷id修改问卷状态
     */
    @PostMapping("/updateTemplateStatus/{id}")
    @ApiOperation("根据问卷id修改问卷状态")
    public ResultBase<Void> updateTemplateStatus(@PathVariable("id") Long id) {
        recordTemplateService.updateTemplateStatus(id);
        return ResultBase.success();
    }

    /**
     * 分页查看问卷基本信息
     */
    @PostMapping("/queryTemplate")
    @ApiOperation("分页查看问卷基本信息")
    public PageResult<RecordTemplateDto> queryTemplate(@RequestBody @Validated QueryTemplateByPageDto dto) {
        Page<RecordTemplateDto> recordTemplateDtoPage = recordTemplateService.queryTemplateByPage(dto);
        return PageResult.from(recordTemplateDtoPage);
    }
}

