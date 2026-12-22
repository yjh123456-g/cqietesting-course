package com.example.controller;


import com.example.dto.base.ResultBase;
import com.example.dto.recordContentDto.AddUpdateContentDto;
import com.example.dto.recordContentDto.BatchAddOrUpdateContentDto;
import com.example.exception.BizAssertUtils;
import com.example.jwt.ThreadLocalTokenContextHolder;
import com.example.jwt.ThreadUserDto;
import com.example.service.RecordWriteContentService;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;
import java.util.List;

/**
 * <p>
 * 患者填写内容表 前端控制器
 * </p>
 *
 * @author cyl
 * @since 2023年02月12日
 */
@RestController
@RequestMapping("/recordWriteContent")
public class RecordWriteContentController {

    @Autowired
    RecordWriteContentService recordWriteContentService;

    /**
     * 填写问卷/修改（随访记录）(新增)
     */
    @ApiOperation("填写问卷（随访记录）(新增)")
    @PostMapping("/addUpdateContent")
    public ResultBase<Void> addUpdateContent(@RequestBody @Valid AddUpdateContentDto dto) {
        //得到当前用户
        ThreadUserDto userDto = ThreadLocalTokenContextHolder.getUserDto();
        recordWriteContentService.addUpdateContent(dto,userDto);
        return ResultBase.success("填写成功");
    }
}

