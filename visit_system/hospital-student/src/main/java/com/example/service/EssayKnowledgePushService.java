package com.example.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.dto.essayKnowledgeDto.*;
import com.example.pojo.EssayKnowledgePush;

/**
 * <p>
 * 知识推送 服务类
 * </p>
 *
 * @author cyl
 * @since 2023年02月01日
 */
public interface EssayKnowledgePushService extends IService<EssayKnowledgePush> {
    /**
     * 新增推送内容
     */
    void addKnowledge(AddOrUpdateKnowledgeDto addOrUpdateKnowledgeDto);

    /**
     * 修改推送内容
     */
    void updateKnowledge(AddOrUpdateKnowledgeDto addOrUpdateKnowledgeDto);

    /**
     * 根据文章id查询文章详细信息
     */
    KnowledgeDto selectKnowledgeById(Integer knowledgeId);

    /**
     * 根据文章id删除文章
     */
    void deleteKnowledgeById(Integer knowledgeId);

    /**
     * 修改阅读量（前端可以设置待30秒什么的才触发），前端传递一次添加多少阅读量？
     */
    void updateReadingVolume(UpdateReadingVolumeDto updateReadingVolumeDto);

    /**
     * 操作关注度，分：新增关注，取消关注
     */
    void updateAttention(UpdateAttentionDto updateAttentionDto);

    /**
     * 修改文章状态（管理员操作）
     */
    void updateKnowledgeStatus(UpdateKnowledgeStatusDto updateKnowledgeStatusDto);

    /**
     * 分页+条件查询文章基本信息
     */
    Page<BasicKnowledgeDto> queryByPage(QueryBasicKnowledgeByPageDto queryBasicKnowledgeByPageDto);
}
