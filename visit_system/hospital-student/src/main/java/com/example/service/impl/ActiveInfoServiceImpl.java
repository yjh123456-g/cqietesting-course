package com.example.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.dto.active.*;
import com.example.dto.essayKnowledgeDto.UpdateAttentionDto;
import com.example.dto.imageRescourceDto.ImageUploadResultDto;
import com.example.exception.BizAssertUtils;
import com.example.jwt.ThreadLocalTokenContextHolder;
import com.example.jwt.ThreadUserDto;
import com.example.mapper.ActiveInfoDao;
import com.example.mapper.BaseUserInfoDao;
import com.example.pojo.ActiveInfo;
import com.example.pojo.BaseUserInfo;
import com.example.pojo.ImageResource;
import com.example.pojo.MedicalAuthorizedHospital;
import com.example.service.ActiveInfoService;
import com.example.service.ImageResourceService;
import com.example.service.MedicalAuthorizedHospitalService;
import com.example.service.common.UserCheckUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * <p>
 * 知识推送 服务实现类
 * </p>
 *
 * @author 作者
 * @since 2023年03月25日
 */
@Service
public class ActiveInfoServiceImpl extends ServiceImpl<ActiveInfoDao, ActiveInfo> implements ActiveInfoService {
    @Autowired
    private ActiveInfoDao activeInfoDao;

    @Autowired
    private BaseUserInfoDao baseUserInfoDao;

    @Autowired
    private ImageResourceService imageResourceService;

    @Resource
    private MedicalAuthorizedHospitalService hospitalService;


    /**
     * 新增推送内容
     */
    @Override
    public void addKnowledge(AddOrUpdateDto3 dto) {
        ActiveInfo activeInfo = new ActiveInfo();
        BeanUtils.copyProperties(dto, activeInfo);
        //得到当前登录的用户
        ThreadUserDto userDto = ThreadLocalTokenContextHolder.getUserDto();
        BaseUserInfo baseUserInfo = baseUserInfoDao.selectById(userDto.getUserId());
        if (activeInfo.getId() == null){
            //创建者
            activeInfo.setPublisherId(userDto.getUserId());
            activeInfo.setPublisherName(baseUserInfo.getUserName());
            this.save(activeInfo);
        }else{
            activeInfo.setUpdateTime(LocalDateTime.now());
            activeInfo.setUpdateUserId(userDto.getUserId());
            this.updateById(activeInfo);
        }
    }

    /**
     * 修改推送内容
     */
    @Override
    public void updateKnowledge(AddOrUpdateDto3 dto) {
        //得到当前登录的用户
        ThreadUserDto userDto = ThreadLocalTokenContextHolder.getUserDto();
        ActiveInfo activeInfo = this.getById(dto.getId());
        BizAssertUtils.notNull(userDto,"当前登录用户异常");
        BizAssertUtils.notNull(userDto.getRole().equals("005222")||
                userDto.getRole().equals("0005888"),"没有权限修改文章");
        BizAssertUtils.notNull(activeInfo,"该活动不存在");
        BizAssertUtils.notNull(activeInfo.getStatus().equals("000002"),"该活动已发布不能修改，请先取消发布活动");
        BeanUtils.copyProperties(dto, activeInfo);
        activeInfo.setUpdateUserId(userDto.getUserId());
        this.updateById(activeInfo);
    }

    /**
     * 根据文章id查询文章详细信息
     */
    @Override
    public ActiveDto selectActiveById(Integer id) {
        ActiveInfo activeInfo = this.getById(id);
        activeInfo.setReading(activeInfo.getReading() + 1);
        this.updateById(activeInfo);
        BizAssertUtils.notNull(activeInfo, "该文章不存在");
        ActiveDto activeDto = new ActiveDto();
        BeanUtils.copyProperties(activeInfo, activeDto);
        MedicalAuthorizedHospital hospital = hospitalService.getById(activeInfo.getHospitalId());
        activeDto.setHospitalName(hospital.getName());
        //根据发布者id查询发布者姓名
        BaseUserInfo baseUserInfo = baseUserInfoDao.selectById(activeInfo.getPublisherId());
        activeDto.setPublisherName(baseUserInfo.getUserName());
        return activeDto;
    }

    /**
     * 根据文章id删除文章
     */
    @Override
    public void deleteActiveById(Integer id) {
        ActiveInfo activeInfo = activeInfoDao.selectById(id);
        BizAssertUtils.notNull(activeInfo,"活动不存在");
        //校验当前登录用户是否是管理员或者是创建者
        ThreadUserDto userDto = ThreadLocalTokenContextHolder.getUserDto();
        BizAssertUtils.isTrue(UserCheckUtil.isAdminOrNurse(userDto.getRole()),"您没有权限");
        this.removeById(id);
    }

    /**
     * 操作关注度，分：新增关注，取消关注
     */
//    @Override
    public void updateAttention(UpdateAttentionDto updateAttentionDto) {
//        activeInfoDao.updateAttention(updateAttentionDto);
    }

    /**
     * 修改文章状态（管理员操作）
     */
    @Override
    public void updateActiveStatus(UpdateActiveStatusDto dto) {
//        BizAssertUtils.isTrue(ThreadLocalTokenContextHolder.getUserDto().getRole().equals("005888"),"您没有权限修改");
        //得到当前登录的用户
//        ThreadUserDto userDto = ThreadLocalTokenContextHolder.getUserDto();
//        BizAssertUtils.isTrue("005888".equals(userDto.getRole()), "当前登录用户不是管理员");
//        BizAssertUtils.isTrue(dto.getStatus().length()==6,"状态传递异常");
        ActiveInfo activeInfo = new ActiveInfo();
        BeanUtils.copyProperties(dto, activeInfo);
        activeInfoDao.updateById(activeInfo);

    }

    /**
     * 查询活动内容
     * @param dto
     * @return
     */
    @Override
    public Page<BasicActiveDto> queryByPage(QueryBasicActiveByPageDto dto) {
        dto.setHospitalId(ThreadLocalTokenContextHolder.getUserDto().getHospitalId());
        Page<ActiveInfo> activeInfoPage = new Page<>(dto.getCurrentPage(),dto.getPageSize());
        LambdaQueryWrapper<ActiveInfo> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(dto.getPublisherName()!=null&&dto.getPublisherName().equals(""),
                ActiveInfo::getPublisherName,dto.getPublisherName())
                .eq(dto.getStatus()!=null&&dto.getStatus().equals(""),
                        ActiveInfo::getStatus,dto.getStatus())
                .eq(ActiveInfo::getHospitalId,dto.getHospitalId())
                .like(dto.getTitle()!=null, ActiveInfo::getTitle, dto.getTitle())
                .ge(dto.getEndTime()!= null, ActiveInfo::getEndTime, dto.getEndTime())
                .le(dto.getBeginTime()!=null, ActiveInfo::getBeginTime, dto.getBeginTime())
        ;
        Page<ActiveInfo> data = activeInfoDao.selectPage(activeInfoPage, lambdaQueryWrapper);

        //设置返回值
        Page<BasicActiveDto> req = new Page<>(data.getCurrent(),dto.getPageSize());
        req.setRecords(data.getRecords().stream().map(item -> {
            BasicActiveDto temp = new BasicActiveDto();
            BeanUtils.copyProperties(item, temp);
            //患者才进行首页图片展示
            if (ThreadLocalTokenContextHolder.getUserDto().getRole().equals("005000")) {
                ImageResource images = imageResourceService.findOneImage(item.getId(), "009003");
                ImageUploadResultDto imageUploadResultDto = new ImageUploadResultDto();
                if(images!=null){
                    BeanUtils.copyProperties(images, imageUploadResultDto);
                }
                temp.setImageUploadResultDto(imageUploadResultDto);
            }
            return temp;
        }).collect(Collectors.toList()));
        req.setTotal(data.getTotal());
        return req;
    }

    /**
     * 查询封面信息
     * @param userDto
     * @return
     */
    @Override
    public List<HomePageDisplayActiveDto> homePageDisplayActive(ThreadUserDto userDto) {
        System.out.println(userDto.getHospitalId());
        BizAssertUtils.isTrue(userDto.getHospitalId()!=null,"医院id不存在");
        LambdaQueryWrapper<ActiveInfo> lambdaQueryWrapper = Wrappers.lambdaQuery();
        lambdaQueryWrapper.eq(ActiveInfo::getHospitalId,userDto.getHospitalId())
                .eq(ActiveInfo::getStatus,"000002")
                //.lt(ActiveInfo::getBeginTime,new Date())
                //.gt(ActiveInfo::getEndTime,new Date())
                .last("limit 5");
        List<ActiveInfo> activeInfos = activeInfoDao.selectList(lambdaQueryWrapper);
        List<HomePageDisplayActiveDto> req = activeInfos.stream().map((item) -> {
            HomePageDisplayActiveDto temp = new HomePageDisplayActiveDto();
            BeanUtils.copyProperties(item, temp);
            List<ImageResource> images = imageResourceService.findImages(item.getId(), "009003");
            if(CollectionUtils.isNotEmpty(images))
                temp.setCover(images.get(0));
            return temp;
        }).collect(Collectors.toList());
        return req;
    }

    /**
     * 新增阅读量 加入 redis 当中
     */
    @Override
    public void updateReadingVolume(Integer id) {
        ActiveInfo activeInfo = activeInfoDao.selectById(id);
        BizAssertUtils.notNull(activeInfo,"活动不存在");
        activeInfo.setId(id);
        activeInfo.setReading(activeInfo.getReading()+1);

        activeInfoDao.updateById(activeInfo);
    }

//    定时任务存入新增的阅读量和关注度
//    @Scheduled(cron = "* */5 * * * ?")
//    public void saveReadingAndAttending(){
//        Set<Integer> keys = redisTemplate.opsForHash().keys(RedisKey.ACTIVE_KEY);
//        if(CollectionUtils.isNotEmpty(keys)) {
//            ActiveInfo activeInfo = new ActiveInfo();
//            List<ActiveInfo> update = keys.stream().map(item -> {
//                activeInfo.setId(item);
//                activeInfo.setReading((Integer) redisTemplate.opsForHash().get(RedisKey.ACTIVE_KEY, item));
//                return activeInfo;
//            }).collect(Collectors.toList());
//            LambdaUpdateWrapper<ActiveInfo> LambdaUpdateWrapper = new LambdaUpdateWrapper<>();
//            update.forEach(i-> {
//                LambdaUpdateWrapper.clear();
//                LambdaUpdateWrapper.eq(ActiveInfo::getId,i.getId());
//                LambdaUpdateWrapper.setSql("reading=reading" + i.getReading());
//            });
//        }
//    }
}
