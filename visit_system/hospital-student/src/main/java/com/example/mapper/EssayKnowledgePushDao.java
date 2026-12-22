package com.example.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.dto.essayKnowledgeDto.QueryBasicKnowledgeByPageDto;
import com.example.dto.essayKnowledgeDto.UpdateAttentionDto;
import com.example.dto.essayKnowledgeDto.UpdateKnowledgeStatusDto;
import com.example.dto.essayKnowledgeDto.UpdateReadingVolumeDto;
import com.example.pojo.EssayKnowledgePush;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

/**
 * <p>
 * 知识推送 Mapper 接口
 * </p>
 *
 * @author cyl
 * @since 2023年02月01日
 */
@Mapper
public interface EssayKnowledgePushDao extends BaseMapper<EssayKnowledgePush> {


    default void addReadingVolume(UpdateReadingVolumeDto updateReadingVolumeDto) {
        UpdateWrapper<EssayKnowledgePush> updateWrapper = new UpdateWrapper<>();
        updateWrapper.set("reading", updateReadingVolumeDto.getReadingVolume())
                .eq("id", updateReadingVolumeDto.getId());
        this.update(null, updateWrapper);
    }

    default void updateAttention(UpdateAttentionDto updateAttentionDto) {
        //根据id得到当前关注度
        EssayKnowledgePush knowledgePush = this.selectById(updateAttentionDto.getId());
        int targetAttention = knowledgePush.getAttention() + updateAttentionDto.getAttention();//变化后的关注度
        if (targetAttention < 0) {
            targetAttention = 0;
        }
        UpdateWrapper<EssayKnowledgePush> updateWrapper = new UpdateWrapper<>();
        updateWrapper.set("attention", targetAttention)
                .eq("id", updateAttentionDto.getId());
        this.update(null, updateWrapper);
    }

    default void updateKnowledgeStatus(UpdateKnowledgeStatusDto updateKnowledgeStatusDto) {
        UpdateWrapper<EssayKnowledgePush> updateWrapper = new UpdateWrapper<>();
        updateWrapper.set("status", updateKnowledgeStatusDto.getStatus())
                .eq("id", updateKnowledgeStatusDto.getId());
        this.update(null, updateWrapper);
    }

    default Page<EssayKnowledgePush> queryByPage(QueryBasicKnowledgeByPageDto pageDto) {
        Page<EssayKnowledgePush> pageInfo = new Page<>(pageDto.getCurrentPage(), pageDto.getPageSize());
        LambdaQueryWrapper<EssayKnowledgePush> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(pageDto.getPublisherId() != null, EssayKnowledgePush::getPublisherId, pageDto.getPublisherId())
                .like(pageDto.getTitle() != null, EssayKnowledgePush::getTitle, pageDto.getTitle())
        ;
//                .le(pageDto.getReading() != null && pageDto.getReading().length == 2, EssayKnowledgePush::getReading, pageDto.getReading()[1])
//                .ge(pageDto.getReading() != null, EssayKnowledgePush::getReading, pageDto.getReading()[0])
//                .le(pageDto.getAttention() != null, EssayKnowledgePush::getAttention, pageDto.getAttention()[1])
//                .ge(pageDto.getAttention() != null, EssayKnowledgePush::getAttention, pageDto.getAttention()[0]);
        this.selectPage(pageInfo, queryWrapper);
        return pageInfo;
    }

    @Select("select max(id) from essay_knowledge_push ")
    Integer selectMaxId();
}
