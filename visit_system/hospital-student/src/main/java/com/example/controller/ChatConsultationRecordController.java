package com.example.controller;


import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.dto.base.PageResult;
import com.example.dto.base.RequestPageBase;
import com.example.dto.base.ResultBase;
import com.example.dto.chatConsultationDto.*;
import com.example.exception.BizAssertUtils;
import com.example.jwt.ThreadLocalTokenContextHolder;
import com.example.mapper.ChatConsultationRecordDao;
import com.example.pojo.ChatConsultationRecord;
import com.example.pojo.ImageResource;
import com.example.service.ChatConsultationRecordService;
import com.example.service.ImageResourceService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 问诊记录表 前端控制器
 * </p>
 *
 * @author cyl
 * @since 2023年02月01日
 */
@Api(value = "问诊信息记录控制器",tags = "问诊推送文档接口")
@RestController
@RequestMapping("/chatConsultationRecord")
public class ChatConsultationRecordController {

    @Autowired
    private ChatConsultationRecordService chatConsultationRecordService;

    @Autowired
    private ChatConsultationRecordDao chatConsultationRecordDao;

    @Autowired
    private ImageResourceService imageResourceService;

    /**
     * 问诊信息存储
     * @param chatInfoDto
     * @return
     */
    @ApiOperation("问诊信息存储")
    @PostMapping("/insertChatInfo")
    public ResultBase<Void> insertChatInfo(@RequestBody @Validated ChatInfoDto chatInfoDto){
        if(chatConsultationRecordService.insertChatInfo(chatInfoDto)) {
            return ResultBase.success();
        } else{
            return ResultBase.fail();
        }
    }

    /**
     * 通过id查询聊天内容
     * @param id
     * @return
     */
    @ApiOperation("通过id查询聊天内容")
    @GetMapping("/queryById/{id}")
    public ResultBase<QueryChatInfoByIdDto> queryById(@PathVariable("id") Integer id){
        QueryChatInfoByIdDto queryChatInfoByIdDto =  chatConsultationRecordService.queryById(id);
        return ResultBase.successData(queryChatInfoByIdDto);
    }

    /**
     * 患者端 问诊历史信息
     * @param dto
     * @return
     */
    @ApiOperation("患者 问诊历史消息")
    @PostMapping("/getPatientHistoryChat")
    public PageResult<HistoryChatDto> getHistoryChat(@RequestBody RequestPageBase dto){
        Page<ChatConsultationRecord> historyChat = chatConsultationRecordService.getHistoryChat(dto);
        List<HistoryChatDto> data = historyChat.getRecords().stream().map(item -> {
            HistoryChatDto historyChatDto = new HistoryChatDto();
            BeanUtil.copyProperties(item, historyChatDto);
            historyChatDto.setCreateTime(item.getCreateTime());
            System.out.println(historyChatDto.getCreateTime());
            List<ImageResource> patientImageList = imageResourceService.findImages(item.getId(), "009007");
            List<ImageResource> nurseImageList = imageResourceService.findImages(item.getId(), "009008");
            historyChatDto.setImagePatientRescourceList(patientImageList);
            historyChatDto.setImageNurseRescourceList(nurseImageList);
            return historyChatDto;
        }).collect(Collectors.toList());
        Page<HistoryChatDto> req = new Page<>(dto.getCurrentPage(),dto.getPageSize());
        req.setRecords(data);
        req.setTotal(historyChat.getTotal());
        return PageResult.from(req);
    }

    /**
     * 护士基本信息
     * @return
     */
    @ApiOperation("获取护士信息")
    @PostMapping("/getNurseInfo")
    public ResultBase<HistoryChatPatientDto> getNurseInfo() {
        BizAssertUtils.isTrue(ThreadLocalTokenContextHolder.getUserDto().getRole().equals("005000"),"您没有访问权限");
        return ResultBase.successData(chatConsultationRecordService.getNurseInfo(ThreadLocalTokenContextHolder.getUserDto()));
    }

    /**
     * 未回复页信息
     * @param dto
     * @return
     */
    @ApiOperation("护士留言板未回复分页列表")
    @PostMapping("/getNurseHistoryChat")
    public PageResult<NurseHistoryChatDto> getNurseHistoryChat(@RequestBody RequestPageBase dto){
       Page<NurseHistoryChatDto> resData = chatConsultationRecordService.getNurseHistoryChat(dto);
        return PageResult.from(resData);
    }

    /**
     * 分页查询病人已回复的聊天信息
     */
    @ApiOperation("查看单个患者已回复的聊天")
    @PostMapping("/queryChatByNurse")
    public PageResult<QueryChatInfoForNurseDto> queryChatByNurse(@RequestBody QueryChatConditionForNurseDto dto) {
        Page<QueryChatInfoForNurseDto> page = chatConsultationRecordService.queryChatByNurse(dto);
        return PageResult.from(page);
    }
    @ApiOperation("查看指定患者聊天")
    @PostMapping("/queryPatientChat")
    public PageResult<QueryChatInfoForNurseDto> queryPatientChat(@RequestBody QueryChatConditionForNurseDto dto) {
        Page<QueryChatInfoForNurseDto> page = chatConsultationRecordService.queryPatientChat(dto);
        return PageResult.from(page);
    }
//    @ApiOperation("点击更改消息状态")
//    @PostMapping ("/setChatStatus")
//    public ResultBase<Void> setChatStatus(@RequestBody ChatStatusDto chatStatusDto){
//        return chatConsultationRecordService.setChatStatus(chatStatusDto);
//    }
}

