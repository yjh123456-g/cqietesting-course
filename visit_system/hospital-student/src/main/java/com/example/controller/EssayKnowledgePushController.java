package com.example.controller;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.dto.base.PageResult;
import com.example.dto.base.ResultBase;
import com.example.dto.essayKnowledgeDto.*;
import com.example.exception.BizAssertUtils;
import com.example.service.EssayKnowledgePushService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * <p>
 * 知识推送 前端控制器
 * </p>
 *
 * @author cyl
 * @since 2023年02月01日
 */
@RestController
@RequestMapping("/knowledgePush")
@Api(tags = "知识推送接口文档")
public class EssayKnowledgePushController {

    @Autowired
    EssayKnowledgePushService essayKnowledgePushService;

    /**
     * 新增推送内容
     */
    @ApiOperation("新增推送内容接口")
    @PostMapping("/addKnowledge")
    public ResultBase<Void> addKnowledge(@RequestBody @Validated AddOrUpdateKnowledgeDto addOrUpdateKnowledgeDto) {
        BizAssertUtils.isNull(addOrUpdateKnowledgeDto.getId(), "新增id应该为空");
        essayKnowledgePushService.addKnowledge(addOrUpdateKnowledgeDto);
        return ResultBase.success("新增成功");
    }

    /**
     * 修改推送内容
     */
    @ApiOperation("修改推送内容接口")
    @PutMapping("/updateKnowledge")
    public ResultBase<Void> updateKnowledge(@RequestBody @Validated AddOrUpdateKnowledgeDto addOrUpdateKnowledgeDto) {
        BizAssertUtils.notNull(addOrUpdateKnowledgeDto.getId(), "修改id不应该为空");
        essayKnowledgePushService.updateKnowledge(addOrUpdateKnowledgeDto);
        return ResultBase.success("修改成功");
    }

    /**
     * 修改阅读量（前端可以设置待30秒什么的才触发），前端传递一次添加多少阅读量？
     */
    @ApiOperation("修改阅读量接口")
    @PutMapping("/updateReadingVolume")
    public ResultBase<Void> updateReadingVolume(@RequestBody @Validated UpdateReadingVolumeDto updateReadingVolumeDto) {
        essayKnowledgePushService.updateReadingVolume(updateReadingVolumeDto);
        return ResultBase.success("修改阅读量成功");
    }

    /**
     * 操作关注度，分：新增关注，取消关注
     */
    @ApiOperation("修改关注度接口")
    @PutMapping("/updateAttention")
    public ResultBase<Void> updateAttention(@RequestBody @Validated UpdateAttentionDto updateAttentionDto) {
        essayKnowledgePushService.updateAttention(updateAttentionDto);
        return ResultBase.success("修改关注度成功");
    }

    /**
     * 修改文章状态（管理员操作）
     */
    @ApiOperation("修改文章状态（管理员操作）")
    @PutMapping("/updateKnowledgeStatus")
    public ResultBase<Void> updateKnowledgeStatus(@RequestBody @Validated UpdateKnowledgeStatusDto updateKnowledgeStatusDto) {
        essayKnowledgePushService.updateKnowledgeStatus(updateKnowledgeStatusDto);
        return ResultBase.success("状态修改成功");
    }

    /**
     * 根据文章id删除文章
     */
    @ApiOperation("根据文章id删除文章接口")
    @DeleteMapping("/deleteKnowledgeById/{knowledgeId}")
    public ResultBase<Void> deleteKnowledgeById(@PathVariable("knowledgeId") Integer knowledgeId) {
        essayKnowledgePushService.deleteKnowledgeById(knowledgeId);
        return ResultBase.success("删除成功");
    }

    /**
     * 分页+条件查询文章基本信息
     */
    @ApiOperation("分页+条件查询文章基本信息")
    @PostMapping("/queryByPage")
    public PageResult<BasicKnowledgeDto> queryByPage(@RequestBody @Validated QueryBasicKnowledgeByPageDto queryBasicKnowledgeByPageDto) {
        Page<BasicKnowledgeDto> dtoPage = essayKnowledgePushService.queryByPage(queryBasicKnowledgeByPageDto);
        return PageResult.from(dtoPage);
    }

    /**
     * 根据文章id查询文章详细信息
     */
    @ApiOperation("根据文章id查询文章详细信息接口")
    @GetMapping("/selectKnowledgeById/{knowledgeId}")
    public ResultBase<KnowledgeDto> selectKnowledgeById(@PathVariable("knowledgeId") Integer knowledgeId) {
        KnowledgeDto knowledgeDto = essayKnowledgePushService.selectKnowledgeById(knowledgeId);
        return ResultBase.successData(knowledgeDto);
    }
}

