package com.example.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.dto.active.*;
import com.example.jwt.ThreadUserDto;
import com.example.pojo.ActiveInfo;

import java.util.List;

/**
 * <p>
 * 知识推送 服务类
 * </p>
 *
 * @author 作者
 * @since 2023年03月25日
 */
public interface ActiveInfoService extends IService<ActiveInfo> {
    /**
     * 新增推送内容
     */
    void addKnowledge(AddOrUpdateDto3 dto);

    /**
     * 修改推送内容
     */
    void updateKnowledge(AddOrUpdateDto3 dto);

    /**
     * 根据文章id查询文章详细信息
     */
    ActiveDto selectActiveById(Integer knowledgeId);

    /**
     * 根据文章id删除文章
     */
    void deleteActiveById(Integer id);

    /**
     * 修改阅读量（前端可以设置待30秒什么的才触发），前端传递一次添加多少阅读量？
     */
    void updateReadingVolume(Integer id);

    /**
     * 操作关注度，分：新增关注，取消关注
     */
//    void updateAttention(UpdateAttentionDto updateAttentionDto);

    /**
     * 修改文章状态（管理员操作）
     */
    void updateActiveStatus(UpdateActiveStatusDto dto);

    /**
     * 分页+条件查询文章基本信息
     */
    Page<BasicActiveDto> queryByPage(QueryBasicActiveByPageDto dto);

    List<HomePageDisplayActiveDto> homePageDisplayActive(ThreadUserDto userDto);
}
