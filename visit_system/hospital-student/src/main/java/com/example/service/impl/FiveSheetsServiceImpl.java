package com.example.service.impl;

import com.example.dto.fiveSheetDto.AddFiveSheetDto;
import com.example.dto.fiveSheetDto.FiveSheetGroupDto;
import com.example.exception.BizAssertUtils;
import com.example.mapper.RecordTemplateDao;
import com.example.pojo.FiveSheets;
import com.example.mapper.FiveSheetsDao;
import com.example.pojo.RecordTemplate;
import com.example.service.FiveSheetsService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.util.List;

/**
 * <p>
 * 护士选中的自动生成的5条记录 服务实现类
 * </p>
 *
 * @author 作者
 * @since 2023年03月26日
 */
@Service
public class FiveSheetsServiceImpl extends ServiceImpl<FiveSheetsDao, FiveSheets> implements FiveSheetsService {

    @Autowired
    FiveSheetsDao fiveSheetsDao;

    @Autowired
    RecordTemplateDao recordTemplateDao;

    @Override
    @Transactional
    public void addFiveSheet(AddFiveSheetDto dto) {
        RecordTemplate recordTemplate = recordTemplateDao.selectById(dto.getTemplateId());
        BizAssertUtils.notNull(recordTemplate, "该问卷不存在");
        BizAssertUtils.isTrue(recordTemplate.getStatus(), "该问卷已经被停用，请重新选择");
        //校验该护士的该周次是否已经有问卷
        FiveSheets fiveSheets = fiveSheetsDao.findByWeekAndNurseId(dto.getNurseId(), dto.getWeek());
        BizAssertUtils.isNull(fiveSheets, "该周次已经存在启用的问卷，请停用之前的问卷或选择修改");
        FiveSheets sheets = new FiveSheets();
        sheets.setReleaseOrder(dto.getWeek());
        sheets.setNurseId(dto.getNurseId());
        sheets.setTemplateId(dto.getTemplateId());
        this.save(sheets);
    }

    @Override
    public List<FiveSheetGroupDto> findFiveSheet(Integer userId) {
        return fiveSheetsDao.findGroupDtoByNurseId(userId);
    }
}
