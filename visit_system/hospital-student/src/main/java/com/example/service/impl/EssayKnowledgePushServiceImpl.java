package com.example.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.common.SnowflakeUtils;
import com.example.dto.essayKnowledgeDto.*;
import com.example.exception.BizAssertUtils;
import com.example.jwt.ThreadLocalTokenContextHolder;
import com.example.jwt.ThreadUserDto;
import com.example.mapper.BasePatientInfoDao;
import com.example.mapper.BaseUserInfoDao;
import com.example.mapper.EssayKnowledgePushDao;
import com.example.pojo.BasePatientInfo;
import com.example.pojo.BaseUserInfo;
import com.example.pojo.EssayKnowledgePush;
import com.example.pojo.ImageResource;
import com.example.service.EssayKnowledgePushService;
import com.example.service.ImageResourceService;
import com.google.common.collect.Lists;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 知识推送 服务实现类
 * </p>
 *
 * @author cyl
 * @since 2023年02月01日
 */
@Service
public class EssayKnowledgePushServiceImpl extends ServiceImpl<EssayKnowledgePushDao, EssayKnowledgePush> implements EssayKnowledgePushService {

    @Autowired
    EssayKnowledgePushDao essayKnowledgePushDao;

    @Autowired
    BaseUserInfoDao baseUserInfoDao;

    @Autowired
    BasePatientInfoDao basePatientInfoDao;

    @Autowired
    ImageResourceService imageResourceService;

    @Autowired
    SnowflakeUtils snowflakeUtils;

    /**
     * 新增推送内容
     */
    @Override
    public void addKnowledge(AddOrUpdateKnowledgeDto dto) {
        EssayKnowledgePush essayKnowledgePush = new EssayKnowledgePush();
        BeanUtils.copyProperties(dto, essayKnowledgePush);
        //得到当前登录的用户
        ThreadUserDto userDto = ThreadLocalTokenContextHolder.getUserDto();
        //创建者
        essayKnowledgePush.setPublisherId(userDto.getUserId());
        this.save(essayKnowledgePush);
        Integer maxId = essayKnowledgePushDao.selectMaxId();
        //存储封面图片
//        imageResourceService.addImages(Lists.newArrayList(dto.getImageDto()), maxId, "009005");

    }

    /**
     * 修改推送内容
     */
    @Override
    public void updateKnowledge(AddOrUpdateKnowledgeDto dto) {
        //得到当前登录的用户
        ThreadUserDto userDto = ThreadLocalTokenContextHolder.getUserDto();
        EssayKnowledgePush knowledgePush = this.getById(dto.getId());
        BizAssertUtils.notNull(userDto, "当前登录用户异常");
        BizAssertUtils.notNull(knowledgePush, "该文章不存在");

        BizAssertUtils.isTrue(userDto.getUserId() == knowledgePush.getPublisherId(), "当前登录用户不是该推送内容的创建者");
        BeanUtils.copyProperties(dto, knowledgePush);
        knowledgePush.setUpdateUserId(userDto.getUserId());
        this.updateById(knowledgePush);
        imageResourceService.deleteImageBySourceIdAndType(dto.getId(), "009005");
        imageResourceService.addImages(Lists.newArrayList(dto.getImageDto()), dto.getId(), "009005");
    }

    /**
     * 根据文章id查询文章详细信息
     */
    @Override
    public KnowledgeDto selectKnowledgeById(Integer knowledgeId) {
        EssayKnowledgePush knowledgePush = this.getById(knowledgeId);
        BizAssertUtils.notNull(knowledgePush, "该文章不存在");
        knowledgePush.setReading(knowledgePush.getReading() + 1);
        this.updateById(knowledgePush);
        KnowledgeDto knowledgeDto = new KnowledgeDto();
        BeanUtils.copyProperties(knowledgePush, knowledgeDto);
//        knowledgeDto.setAttention(knowledgePush.getAttention());
//        knowledgeDto.setId(knowledgePush.getId());
//        knowledgeDto.setContent(knowledgePush.getContent());
//        knowledgeDto.setCreateTime(knowledgePush.getCreateTime());
//        knowledgeDto.setReading(knowledgePush.getReading());
//        knowledgeDto.setStatus(knowledgePush.getStatus());
//        knowledgeDto.setPublisherId(knowledgePush.getPublisherId());
//        knowledgeDto.setTitle(knowledgePush.getTitle());
        //根据发布者id查询发布者姓名
        BasePatientInfo basePatientInfo = basePatientInfoDao.selectById(knowledgePush.getPublisherId());
        BaseUserInfo baseUserInfo = new BaseUserInfo();
        if (basePatientInfo != null) {
            baseUserInfo = baseUserInfoDao.selectById(basePatientInfo.getUserId());//发布者是护士
        } else {
            baseUserInfo = baseUserInfoDao.selectById(knowledgePush.getPublisherId());//发布者是管理员
        }
        knowledgeDto.setPublisherName(baseUserInfo.getUserName());
        return knowledgeDto;
    }

    /**
     * 根据文章id删除文章
     */
    @Override
    public void deleteKnowledgeById(Integer knowledgeId) {
        //校验当前登录用户是否是管理员或者是创建者
        ThreadUserDto userDto = ThreadLocalTokenContextHolder.getUserDto();
        EssayKnowledgePush knowledgePush = this.getById(knowledgeId);
        BizAssertUtils.isTrue("005888".equals(userDto.getRole()) || userDto.getUserId() == knowledgePush.getPublisherId(), "当前登录用户无删除该记录的权限");
        this.removeById(knowledgeId);
    }

    /**
     * 操作关注度，分：新增关注，取消关注
     */
    @Override
    public void updateAttention(UpdateAttentionDto updateAttentionDto) {
        essayKnowledgePushDao.updateAttention(updateAttentionDto);
    }

    /**
     * 修改文章状态（管理员操作）
     */
    @Override
    public void updateKnowledgeStatus(UpdateKnowledgeStatusDto updateKnowledgeStatusDto) {
        //TODO 校验当前用户是否是管理员
        //得到当前登录的用户
        ThreadUserDto userDto = ThreadLocalTokenContextHolder.getUserDto();
        BizAssertUtils.isTrue("005888".equals(userDto.getRole()), "当前登录用户不是管理员");
        BizAssertUtils.isTrue(updateKnowledgeStatusDto.getStatus().length() == 6, "状态传递异常");

        essayKnowledgePushDao.updateKnowledgeStatus(updateKnowledgeStatusDto);
    }

    @Override
    public Page<BasicKnowledgeDto> queryByPage(QueryBasicKnowledgeByPageDto queryBasicKnowledgeByPageDto) {
        Page<EssayKnowledgePush> pageInfo = essayKnowledgePushDao.queryByPage(queryBasicKnowledgeByPageDto);
        Page<BasicKnowledgeDto> dtoPage = new Page<>();
        BeanUtils.copyProperties(pageInfo, dtoPage, "records");
        List<BasicKnowledgeDto> list = new ArrayList<>();
        if (pageInfo.getRecords() != null) {
            list = pageInfo.getRecords().stream().map((item) -> {
                BasicKnowledgeDto basicKnowledgeDto = new BasicKnowledgeDto();
                basicKnowledgeDto.setTitle(item.getTitle());
                basicKnowledgeDto.setAttention(item.getAttention());
                basicKnowledgeDto.setId(item.getId());
                basicKnowledgeDto.setCreateTime(item.getCreateTime());
                basicKnowledgeDto.setReading(item.getReading());
                basicKnowledgeDto.setStatus(item.getStatus());
                basicKnowledgeDto.setFileurl(item.getFileurl());
                //根据发布者id查询发布者姓名
                BasePatientInfo basePatientInfo = basePatientInfoDao.selectById(item.getPublisherId());
                BaseUserInfo baseUserInfo = new BaseUserInfo();
                if (basePatientInfo != null) {
                    baseUserInfo = baseUserInfoDao.selectById(basePatientInfo.getUserId());//发布者是护士
                } else {
                    baseUserInfo = baseUserInfoDao.selectById(item.getPublisherId());//发布者是管理员
                }
                basicKnowledgeDto.setPublisherName(baseUserInfo.getUserName());
                //封面图片
                List<ImageResource> images = imageResourceService.findImages(item.getId(), "009005");
                if (!CollectionUtils.isEmpty(images)) {
                    basicKnowledgeDto.setImageUrl(images.get(0).getFileUrl());
                }
                return basicKnowledgeDto;
            }).collect(Collectors.toList());
        }
        dtoPage.setRecords(list);
        return dtoPage;
    }

    /**
     * 新增阅读量（前端可以设置待30秒什么的才触发），前端传递一次添加多少阅读量？
     */
    @Override
    public void updateReadingVolume(UpdateReadingVolumeDto updateReadingVolumeDto) {
        essayKnowledgePushDao.addReadingVolume(updateReadingVolumeDto);
    }
}
