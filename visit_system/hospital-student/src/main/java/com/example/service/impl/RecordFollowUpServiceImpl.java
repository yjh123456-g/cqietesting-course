package com.example.service.impl;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.common.DataDictionaryTypeEnum;
import com.example.dto.RecordProblemDto.ProblemDto;
import com.example.dto.basePatientDto.ConfirmEducationDto;
import com.example.dto.basePatientDto.PatientInfoDto;
import com.example.dto.recordContentDto.RecordWriteContentDto;
import com.example.dto.recordFollowUpDto.*;
import com.example.dto.recordOptionDto.RecordOptionDto;
import com.example.dto.recordTemplateDto.TemplateDto;
import com.example.exception.BizAssertUtils;
import com.example.jwt.ThreadUserDto;
import com.example.mapper.*;
import com.example.pojo.*;
import com.example.service.DataDictionaryService;
import com.example.service.RecordFollowUpService;
import com.example.service.RecordTemplateService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 随访记录 服务实现类
 * </p>
 *
 * @author cyl
 * @since 2023年02月01日
 */
@Service
public class RecordFollowUpServiceImpl extends ServiceImpl<RecordFollowUpDao, RecordFollowUp> implements RecordFollowUpService {

    private static final Long DEFAULT_TERM = 30L;//默认的问卷填写时间，30天
    @Autowired
    private RecordFollowUpDao recordFollowUpDao;
    @Autowired
    private BasePatientInfoDao basePatientInfoDao;
    @Autowired
    private BaseUserInfoDao baseUserInfoDao;
    @Autowired
    private RecordTemplateDao recordTemplateDao;
    @Autowired
    private RecordTemplateService recordTemplateService;
    @Autowired
    private RecordWriteContentDao recordWriteContentDao;
    @Autowired
    private FiveSheetsDao fiveSheetsDao;
    @Resource
    @Lazy
    private DataDictionaryService dataDictionaryService;

//    @Value("#{${education.time:{}}}}")
//    private Map<String, Integer> educationMap;


    @Override
    public void releaseRecord(ReleaseRecordDto releaseRecordDto, ThreadUserDto userDto) {
        List<RecordFollowUp> targetList = new ArrayList<>();
        //校验传递的患者是否都是患者
        Integer count = baseUserInfoDao.findPatientByPatientList(releaseRecordDto.getPatientIds());
        BizAssertUtils.isTrue(count == releaseRecordDto.getPatientIds().size(), "当前选择的患者中有些不是患者");
        //校验问题模板是否存在
        RecordTemplate recordTemplate = recordTemplateDao.selectById(releaseRecordDto.getTemplateId());
        BizAssertUtils.notNull(recordTemplate, "当前选择的问卷模板不存在");
        BizAssertUtils.isTrue(recordTemplate.getStatus(), "该问卷被停用，请重新选择");

        for (Integer patientId : releaseRecordDto.getPatientIds()) {
            RecordFollowUp recordFollowUp = new RecordFollowUp();
            recordFollowUp.setNurseId(userDto.getUserId());//护士id
            recordFollowUp.setPatientId(patientId);//患者id
            recordFollowUp.setReleaseTime(releaseRecordDto.getReleaseTime());//开始时间
            recordFollowUp.setDeadline(releaseRecordDto.getDeadline());//结束时间
            recordFollowUp.setTemplateId(releaseRecordDto.getTemplateId());//那一份问卷
            targetList.add(recordFollowUp);
        }
        this.saveBatch(targetList);
    }

    @Override
    public RecordCompleteVo queryRecordById(Integer recordId) {
        RecordCompleteVo vo = new RecordCompleteVo();
        RecordFollowUp recordFollowUp = recordFollowUpDao.selectById(recordId);
        BizAssertUtils.notNull(recordFollowUp, "随访记录不存在");
        vo.setId(recordFollowUp.getId());
        vo.setDeadline(recordFollowUp.getDeadline());
        vo.setStatus(recordFollowUp.getStatus());
        vo.setReleaseTime(recordFollowUp.getReleaseTime());
        //根据模板id拿到问卷全部记录
        TemplateDto templateDto = recordTemplateService.queryTemplateById(recordFollowUp.getTemplateId());
        //得到全部的问题id集合
        List<Long> problemIds = templateDto.getProblemDtoList().stream().map(ProblemDto::getId).collect(Collectors.toList());
        //根据问题id集合查询患者填写情况
        List<RecordWriteContent> writeContents = recordWriteContentDao.queryContentByProblemIds(problemIds, recordId);
        if (!CollectionUtils.isEmpty(writeContents)) {
            //按照问题id进行分组
            Map<Long, RecordWriteContent> contentMap = writeContents.stream().collect(Collectors.toMap(RecordWriteContent::getBindProblem, Function.identity()));
            templateDto.getProblemDtoList().forEach(item -> {
                RecordWriteContent writeContent = contentMap.remove(item.getId());
                //如果被填写
                if (Objects.nonNull(writeContent)) {
                    RecordWriteContentDto writeContentDto = new RecordWriteContentDto();
                    writeContentDto.setId(writeContent.getId());
                    writeContentDto.setBindPatient(recordFollowUp.getPatientId());
                    writeContentDto.setContent(writeContent.getContent());
                    //选择题
                    if (!CollectionUtils.isEmpty(item.getOptions())) {
                        List<RecordOptionDto> options = item.getOptions();
                        //按照选项id进行划分
                        Map<Integer, RecordOptionDto> optionDtoMap = options.stream().collect(Collectors.toMap(RecordOptionDto::getId, Function.identity()));
                        //选项
                        if (writeContent.getBindOption() != null && !"".equals(writeContent.getBindOption())) {
                            String[] split = writeContent.getBindOption().split("-");
                            if (split.length > 0) {
                                List<Integer> integerList = new ArrayList<>();
                                for (String s : split) {
                                    //将该选项置为选中状态
                                    optionDtoMap.get(Integer.parseInt(s)).setChecked(true);
                                    integerList.add(Integer.parseInt(s));
                                }
                                //重新封装选项状态
//                                item.setOptions(new ArrayList<>(optionDtoMap.values()));
                                writeContentDto.setBindOptions(integerList);
                            } else {
                                writeContentDto.setBindOptions(new ArrayList<>());
                            }
                        }
                    }
                    //封装患者填写情况
                    item.setWriteDto(writeContentDto);
                }
            });
        }
        vo.setTemplateDto(templateDto);
        return vo;
    }

    @Override
    public Page<BasicRecordDto> queryBasicRecordByPage(QueryContentByPageDto dto, Integer nurseId) {
        Page<BasicRecordDto> dtoPage = new Page<>(dto.getCurrentPage(), dto.getPageSize());
        dtoPage = recordFollowUpDao.queryBasicRecordByPage(dto, dtoPage, nurseId);
        return dtoPage;
    }

    /**
     * 判断患者随访是否完成
     *
     * @param nurseUserId
     * @param patientId
     * @return
     */
    public boolean isCompelectRecored(Integer nurseUserId, Integer patientId) {
        LambdaQueryWrapper<FiveSheets> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(FiveSheets::getNurseId, nurseUserId);
        List<FiveSheets> fiveSheets = fiveSheetsDao.selectList(lambdaQueryWrapper);
        if (CollectionUtils.isEmpty(fiveSheets)) {
            return false;
        }
        if (fiveSheets.size() == 5) return false;
        List<Long> fiveIds = fiveSheets.stream().map(item -> item.getTemplateId()).collect(Collectors.toList());
        LambdaQueryWrapper<RecordFollowUp> lambdaQueryWrapper1 = new LambdaQueryWrapper<>();
        lambdaQueryWrapper1.in(RecordFollowUp::getId, fiveIds)
                .eq(RecordFollowUp::getPatientId, patientId);
        List<RecordFollowUp> recordFollowUps = recordFollowUpDao.selectList(lambdaQueryWrapper1);

        if (recordFollowUps == null) return false;

        for (RecordFollowUp recordFollowUp : recordFollowUps) {
            if (recordFollowUp.getStatus().equals("002001")) {
                return false;
            }
        }
        return true;
    }

    private Map<String, Integer> getFiveSheetTimeConfig(){
        List<DataDictionary> list =  dataDictionaryService.getDictionaryByType(DataDictionaryTypeEnum.TYPE_OF_RECORD_FOLLOW_UP.getCode());
        Map<String, Integer> map = new HashMap<>();
        for (DataDictionary data: list){
            String[] arr = data.getCode().split("_");
            map.put(arr[0], Integer.parseInt(arr[1]));
        }
        return map;
    }
    /**
     * 自动生成随访记录
     *
     * @param confirmEducationDto
     * @param nurseId
     */
    @Override
    public boolean createRecordByUserCreateTime(ConfirmEducationDto confirmEducationDto, Integer nurseId) {
        Map<String, Integer> map = getFiveSheetTimeConfig();
        List<FiveSheets> fiveSheets = fiveSheetsDao.findByNurseId(nurseId);
        BizAssertUtils.notEmpty(fiveSheets, "还没有配置宣教模版");
        List<RecordFollowUp> followUps = new ArrayList<>();//生成的记录
        Date curDate = DateUtil.parseDate(confirmEducationDto.getStartDate());
        if (curDate == null) curDate = DateUtil.date();
        for (FiveSheets sheets: fiveSheets){
            RecordFollowUp recordFollowUp = new RecordFollowUp();
            recordFollowUp.setNurseId(nurseId);
            recordFollowUp.setPatientId(confirmEducationDto.getPatientId());
            Date startTime = DateUtil.beginOfDay(DateUtil.offsetDay(curDate, map.get(sheets.getReleaseOrder() + "0")));
            Date endTime = DateUtil.offsetMillisecond(DateUtil.endOfDay(DateUtil.offsetDay(curDate, map.get(sheets.getReleaseOrder() + "1"))),  -500) ;
            recordFollowUp.setReleaseTime(LocalDateTimeUtil.of(startTime));//开始时间
            recordFollowUp.setDeadline(LocalDateTimeUtil.of(endTime));//结束时间
            recordFollowUp.setTemplateId(sheets.getTemplateId());
            followUps.add(recordFollowUp);
        }
        if (!CollectionUtils.isEmpty(followUps))
            this.saveBatch(followUps);
        return true;
//        for (int i = 0; i < fiveSheets.size() - 1; i++) {
//            FiveSheets sheets = fiveSheets.get(i);
//            RecordFollowUp recordFollowUp = new RecordFollowUp();
//            recordFollowUp.setNurseId(nurseId);
//            recordFollowUp.setPatientId(patientId);
//            recordFollowUp.setReleaseTime(createTime.plusDays((sheets.getReleaseOrder() - 1) * 7L));//开始时间
//            recordFollowUp.setDeadline(createTime.plusDays((fiveSheets.get(i + 1).getReleaseOrder() - 1) * 7L));//结束时间
//            recordFollowUp.setTemplateId(sheets.getTemplateId());
//            followUps.add(recordFollowUp);
//        }
        //处理最后一份
//        if (!CollectionUtils.isEmpty(fiveSheets)) {
//            FiveSheets sheets = fiveSheets.get(fiveSheets.size() - 1);
//            RecordFollowUp recordFollowUp = new RecordFollowUp();
//            recordFollowUp.setNurseId(nurseId);
//            recordFollowUp.setPatientId(patientId);
//            recordFollowUp.setReleaseTime(createTime.plusDays((sheets.getReleaseOrder() - 1) * 7L));//开始时间
//            recordFollowUp.setDeadline(createTime.plusDays(DEFAULT_TERM));
//            recordFollowUp.setTemplateId(sheets.getTemplateId());
//            followUps.add(recordFollowUp);
//        }
//        if (!CollectionUtils.isEmpty(followUps))
//            this.saveBatch(followUps);
    }

    @Override
    public Map<String, Integer> createRecordByDefaultSheet(Integer patientId, Integer nurseId) {
        FiveSheets weekAndNurseId = fiveSheetsDao.findByWeekAndNurseId(nurseId, 0);
        BizAssertUtils.notNull(weekAndNurseId, "未设置自动发放的问卷");
        RecordFollowUp followUp = new RecordFollowUp();
        followUp.setNurseId(nurseId);
        followUp.setStatus("002001");
        followUp.setPatientId(patientId);
        Map<String, Integer> map = getFiveSheetTimeConfig();
        Date startTime = DateUtil.beginOfDay(DateUtil.offsetDay(new Date(), map.get("00")));
        Date endTime = DateUtil.offsetMillisecond(DateUtil.endOfDay(DateUtil.offsetDay(new Date(), map.get("01"))),  -500) ;
        followUp.setReleaseTime(LocalDateTimeUtil.of(startTime));//开始时间
        followUp.setDeadline(LocalDateTimeUtil.of(endTime));//结束时间
//        followUp.setReleaseTime(LocalDateTime.now());
//        followUp.setDeadline(LocalDateTime.now().plusDays(7));
        followUp.setTemplateId(weekAndNurseId.getTemplateId());
        boolean save = this.save(followUp);
        if (save) {
            RecordFollowUp recordFollowUp = recordFollowUpDao.selectOne(Wrappers.lambdaQuery(RecordFollowUp.class)
                    .eq(RecordFollowUp::getPatientId, patientId).orderByAsc(RecordFollowUp::getId).last("limit 1"));
//            Integer nowestRecord = recordFollowUpDao.findNowestRecord();
            HashMap<String, Integer> hashMap = new HashMap<>();
//            hashMap.put("recordId", nowestRecord);
            hashMap.put("recordId", recordFollowUp.getId());
            return hashMap;
        }
        BizAssertUtils.isFalse(true, "自动问卷发放异常");
        return null;
    }

    @Override
    public Page<PatientRecordDto> queryPatientByRecordStatus(QueryPatientDto dto) {

//        Page<PatientRecordDto> pageInfo = new Page<>(dto.getCurrentPage(), dto.getPageSize());
        Page<RecordFollowUp> pageInfo = new Page<>(dto.getCurrentPage(), dto.getPageSize());
        LambdaQueryWrapper<RecordFollowUp> wrapper = Wrappers.lambdaQuery(RecordFollowUp.class);
        if (StrUtil.equals("pending", dto.getTarget())){
            wrapper.eq(RecordFollowUp::getStatus, "002001");
        }
        wrapper.eq(RecordFollowUp::getNurseId, dto.getNurseId());
        wrapper.orderByAsc(RecordFollowUp::getDeadline);
        pageInfo = recordFollowUpDao.selectPage(pageInfo, wrapper);
        List<RecordFollowUp> list = pageInfo.getRecords();
        if (list == null || list.size() == 0){
            Page<PatientRecordDto> rtnPage = new Page<>(dto.getCurrentPage(), dto.getPageSize());
            rtnPage.setTotal(0);
            return rtnPage;
        }
        StringBuilder ids = new StringBuilder();
        for (RecordFollowUp recordFollowUp: list){
            if (ids.length() > 0) ids.append(",");
            ids.append(recordFollowUp.getPatientId());
        }
        List<Map<String, Objects>> rtnlist = recordFollowUpDao.selectPatientInfos(ids.toString());
        List<PatientRecordDto> patientRecordList = new ArrayList<>();
        Map<Integer, Integer> invalidMap = new HashMap<>();
        for (RecordFollowUp recordFollowUp: list){
            Map<String, Object> patientInfo = null;
            for (Map map: rtnlist){
                Integer id = Integer.parseInt(""+map.get("id"));
                log.error("====== id=" + id + ", patientid=" + recordFollowUp.getPatientId());
                if (id.intValue() == recordFollowUp.getPatientId().intValue()){
                    log.error("====== id=" + id + ", patientid=" + recordFollowUp.getPatientId() + " break;");
                    patientInfo = map;
                    break;
                }
            }
            if (patientInfo == null) continue;;
            PatientRecordDto patientRecordDto = new PatientRecordDto();
            patientRecordDto.setHeadUrl(""+patientInfo.get("headUrl"));
            patientRecordDto.setCreateTime(LocalDateTimeUtil.formatNormal(recordFollowUp.getCreateTime()));
            Duration du = Duration.between(LocalDateTime.now(), recordFollowUp.getDeadline());
            patientRecordDto.setDeadlineTime((int) du.toDays());
//            if (du.toDays() < 0){
//                Integer invalids = invalidMap.get(recordFollowUp.getPatientId());
//                if (invalids == null) invalids = 1;
//                invalids++;
//                invalidMap.put(recordFollowUp.getPatientId(), invalids);
//            }

            patientRecordDto.setInvalid(recordFollowUp.getDeadline().isBefore(LocalDateTime.now())?1:0);
            patientRecordDto.setNextTime(LocalDateTimeUtil.formatNormal(recordFollowUp.getDeadline()));
            patientRecordDto.setStatus(recordFollowUp.getStatus());
            patientRecordDto.setName("" + patientInfo.get("sexname"));
            patientRecordDto.setPhone("" + patientInfo.get("phone"));
            patientRecordDto.setType("" + patientInfo.get("operationtype"));
            patientRecordDto.setPatientId(Integer.parseInt("" + patientInfo.get("id")));
            patientRecordDto.setId(recordFollowUp.getId());
            patientRecordList.add(patientRecordDto);
        }
        Page<PatientRecordDto> rtnPage = new Page<>(dto.getCurrentPage(), dto.getPageSize());
        BeanUtils.copyProperties(pageInfo, rtnPage);
        rtnPage.setRecords(patientRecordList);

//        pageInfo = recordFollowUpDao.findPatientByRecordStatus(dto, pageInfo);
        return rtnPage;
    }

    @Override
    public Page<QueryFollowUpResultDto> queryFollowUpByPatientId(QueryFollowUpByPatientIdDto dto) {
        Page<PatientRecordDto> pageInfo = new Page<>(dto.getCurrentPage(), dto.getPageSize());
        return recordFollowUpDao.queryFollowUpByPatientId(dto, pageInfo);
    }

    @Override
    public FollowUpPatientDto queryFollowUpPatient(Integer patientId) {
        FollowUpPatientDto dto = basePatientInfoDao.queryFollowUpPatient(patientId);
        if (dto.getType() != null) {
            dto.setIsOperation(true);
        }
        return dto;
    }

    @Override
    @Transactional
    public void deleteRecord(Integer recordId, ThreadUserDto userDto) {
        //根据随访记录id，查询该随访记录信息
        RecordFollowUp recordFollowUp = this.getById(recordId);
        BizAssertUtils.notNull(recordFollowUp, "该随访记录不存在");
        BizAssertUtils.isTrue(userDto.getRole().equals("005888") || userDto.getUserId().equals(recordFollowUp.getNurseId()), "当前登录用户无权限删除该数据");
        //如果该随访记录被填写，删除填写情况
        List<RecordWriteContent> writeContentList = recordWriteContentDao.findByRecordId(recordId);
        if (!CollectionUtils.isEmpty(writeContentList)) {
            List<Integer> collect = writeContentList.stream().map(RecordWriteContent::getId).collect(Collectors.toList());
            //删除这些填写数据
            recordWriteContentDao.deleteBatchIds(collect);
        }
        //删除随访记录
        this.removeById(recordId);
    }

    @Override
    public RecordFollowUpDto queryRecord(Integer recordId) {
        return recordFollowUpDao.queryRecord(recordId);
    }

}
