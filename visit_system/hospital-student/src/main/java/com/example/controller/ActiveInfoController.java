package com.example.controller;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.dto.active.*;
import com.example.dto.base.ListResult;
import com.example.dto.base.PageResult;
import com.example.dto.base.ResultBase;
import com.example.exception.BizAssertUtils;
import com.example.jwt.ThreadLocalTokenContextHolder;
import com.example.service.ActiveInfoService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * <p>
 * 知识推送
 * </p>
 *
 * @author 作者
 * @since 2023年03月25日
 */
@Api(tags = "活动接口文档")
@RestController
@RequestMapping("/activeInfo")
public class ActiveInfoController {


    @Autowired
    private ActiveInfoService activeInfoService;

    /**
     * 新增活动
     */
    @ApiOperation("新增活动内容接口333")
    @PostMapping("/addActive")
    public ResultBase<Void> addActive(@RequestBody @Validated AddOrUpdateDto3 dto) {
        BizAssertUtils.isNull(dto.getId(), "新增id应该为空");
        activeInfoService.addKnowledge(dto);
        return ResultBase.success("新增成功");
    }

    /**
     * 修改活动内容
     */
    @ApiOperation("修改活动内容接口")
    @PutMapping("/updateActive")
    public ResultBase<Void> updateKnowledge(@RequestBody @Validated AddOrUpdateDto3 dto) {
        BizAssertUtils.notNull(dto.getId(), "修改id不应该为空");
        activeInfoService.updateKnowledge(dto);
        return ResultBase.success("修改成功");
    }

    /**
     * 修改阅读量（redis定时请求）
     */
    @ApiOperation("修改阅读量接口")
    @PostMapping("/updateReadingVolume")
    public ResultBase<Void> updateReadingVolume(@PathVariable("id") Integer id) {
        activeInfoService.updateReadingVolume(id);
        return ResultBase.success("修改阅读量成功");
    }

    /**
     * 操作关注度，分：新增关注，取消关注
     */
//    @ApiOperation("修改关注度接口")
//    @PutMapping("/updateAttention")
//    public ResultBase<Void> updateAttention(@RequestBody @Validated UpdateAttentionDto updateAttentionDto) {
//        activeInfoService.updateAttention(updateAttentionDto);
//        return ResultBase.success("修改关注度成功");
//    }

    /**
     * 修改文章状态（管理员操作）
     */
    @ApiOperation("修改文章状态（管理员操作）")
    @PutMapping("/updateKnowledgeStatus")
    public ResultBase<Void> updateKnowledgeStatus(@RequestBody @Validated UpdateActiveStatusDto dto) {
        activeInfoService.updateActiveStatus(dto);
        return ResultBase.success("状态修改成功");
    }

    /**
     * 根据文章id删除文章
     */
    @ApiOperation("根据活动id删除文章接口")
    @PostMapping("/deleteById/{id}")
    public ResultBase<Void> deleteKnowledgeById(@PathVariable("id") Integer id) {
        activeInfoService.deleteActiveById(id);
        return ResultBase.success("删除成功");
    }

    /**
     * 分页+条件查询文章基本信息
     */
    @ApiOperation("分页+条件查询活动基本信息")
    @PostMapping("/queryByPage")
    public PageResult<BasicActiveDto> queryByPage(@RequestBody @Validated QueryBasicActiveByPageDto dto) {
        Page<BasicActiveDto> dtoPage = activeInfoService.queryByPage(dto);
        return PageResult.from(dtoPage);
    }

    /**
     * 根据活动id查询文章详细信息
     */
    @ApiOperation("根据活动id查询活动详细信息接口")
    @GetMapping("/selectKnowledgeById/{id}")
    public ResultBase<ActiveDto> selectKnowledgeById(@PathVariable("id") Integer id) {
        ActiveDto knowledgeDto = activeInfoService.selectActiveById(id);
        return ResultBase.successData(knowledgeDto);
    }

    @ApiOperation("首页展示最新的五条活动（可能不存在五条的情况）")
    @PostMapping("/homePageDisplayActive")
    public ListResult<HomePageDisplayActiveDto> homePageDisplayActive() {
       return ListResult.from(activeInfoService.homePageDisplayActive(ThreadLocalTokenContextHolder.getUserDto()));
    }
}

