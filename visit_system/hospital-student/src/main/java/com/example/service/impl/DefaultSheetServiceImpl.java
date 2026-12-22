package com.example.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.dto.defaultSheetDto.DefaultSheetCreateDto;
import com.example.dto.defaultSheetDto.DefaultSheetFindByPageDto;
import com.example.dto.defaultSheetDto.DefaultSheetPageResultDto;
import com.example.exception.BizAssertUtils;
import com.example.mapper.BaseUserInfoDao;
import com.example.mapper.DefaultSheetDao;
import com.example.mapper.RecordTemplateDao;
import com.example.pojo.BaseUserInfo;
import com.example.pojo.DefaultSheet;
import com.example.pojo.RecordTemplate;
import com.example.service.DefaultSheetService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author 作者
 * @since 2023年04月20日
 */
@Service
public class DefaultSheetServiceImpl extends ServiceImpl<DefaultSheetDao, DefaultSheet> implements DefaultSheetService {


    @Autowired
    BaseUserInfoDao baseUserInfoDao;

    @Autowired
    DefaultSheetDao defaultSheetDao;

    @Autowired
    RecordTemplateDao recordTemplateDao;

    @Override
    public void createAssociations(DefaultSheetCreateDto dto) {
        BaseUserInfo baseUserInfo = baseUserInfoDao.selectById(dto.getUserId());
        BizAssertUtils.notNull(baseUserInfo, "当前管理员不存在");
        BizAssertUtils.isTrue(baseUserInfo.getPassword().equals(dto.getPassword()), "密码输入错误请重新输入");
        //查看该问卷是否已经存在
        DefaultSheet byTemplate = defaultSheetDao.findByTemplate(dto.getTemplateId());
        BizAssertUtils.isNull(byTemplate, "该问卷已经存在关联关系，不允许重复添加");
        //如果现在没有启用的问卷，默认启用
        List<DefaultSheet> byStatus = defaultSheetDao.findByStatus(true);

        DefaultSheet defaultSheet = new DefaultSheet();
        defaultSheet.setTemplateId(dto.getTemplateId());
        defaultSheet.setUserId(dto.getUserId());
        if (CollectionUtils.isEmpty(byStatus)) {
            defaultSheet.setStatus(true);
        }
        this.save(defaultSheet);
    }

    @Override
    public void deleteAssociations(Integer id) {
        DefaultSheet byId = this.getById(id);
        BizAssertUtils.notNull(byId, "该关联关系不存在");
        BizAssertUtils.isFalse(byId.getStatus(), "请先停用，再删除");
        this.removeById(id);
    }

    @Override
    public Page<DefaultSheetPageResultDto> findAssociationsByPage(DefaultSheetFindByPageDto dto) {

        Page<DefaultSheet> page = this.page(new Page<>(dto.getCurrentPage(), dto.getPageSize()));

        Page<DefaultSheetPageResultDto> dtoPage = new Page<>();
        BeanUtils.copyProperties(page, dtoPage, "records");
        List<DefaultSheetPageResultDto> resultDtoList = new ArrayList<>();
        if (!CollectionUtils.isEmpty(page.getRecords())) {
            //根据创建者id查询创建者信息
            Set<Integer> userIdSet = page.getRecords().stream().map(DefaultSheet::getUserId).collect(Collectors.toSet());
            List<BaseUserInfo> baseUserInfos = baseUserInfoDao.selectBatchIds(userIdSet);
            Map<Integer, String> userNameMap = baseUserInfos.stream().collect(Collectors.toMap(BaseUserInfo::getId, BaseUserInfo::getUserName));
            //根据问卷模板id查询问卷模板信息
            Set<Long> templateIdSet = page.getRecords().stream().map(DefaultSheet::getTemplateId).collect(Collectors.toSet());
            List<RecordTemplate> recordTemplates = recordTemplateDao.selectBatchIds(templateIdSet);
            Map<Long, String> templateNameMap = recordTemplates.stream().collect(Collectors.toMap(RecordTemplate::getId, RecordTemplate::getTitle));
            resultDtoList = page.getRecords().stream().map(item -> {
                DefaultSheetPageResultDto pageDto = new DefaultSheetPageResultDto();
                pageDto.setId(item.getId());
                pageDto.setStatus(item.getStatus());
                pageDto.setUserName(userNameMap.get(item.getId()));
                pageDto.setTemplateName(templateNameMap.get(item.getTemplateId()));
                return pageDto;
            }).collect(Collectors.toList());
        }
        dtoPage.setRecords(resultDtoList);
        return dtoPage;
    }

    @Override
    public void updateAssociationsStatus(Integer id) {

        DefaultSheet byId = this.getById(id);
        BizAssertUtils.notNull(byId, "该记录不存在");
        //停用
        if (byId.getStatus()) {
            byId.setStatus(false);
        } else {
            //启用
            List<DefaultSheet> byStatus = defaultSheetDao.findByStatus(true);
            if (CollectionUtils.isEmpty(byStatus)) {
                byId.setStatus(true);
            } else {
                BizAssertUtils.isFalse(true, "存在已经启用的关联关系，请先停用");
            }
        }
        this.updateById(byId);
    }
}
