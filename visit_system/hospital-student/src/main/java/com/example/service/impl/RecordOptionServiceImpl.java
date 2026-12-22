package com.example.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.dto.recordOptionDto.BatchAddOrUpdateOptionsDto;
import com.example.dto.recordOptionDto.OptionAddOrUpdateDto;
import com.example.dto.recordOptionDto.RecordOptionDto;
import com.example.dto.recordOptionDto.RemoveOptionsDto;
import com.example.exception.BizAssertUtils;
import com.example.mapper.RecordOptionDao;
import com.example.mapper.RecordProblemDao;
import com.example.pojo.RecordOption;
import com.example.service.RecordOptionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 记录选择题选项表 服务实现类
 * </p>
 *
 * @author cyl
 * @since 2023年02月12日
 */
@Service
public class RecordOptionServiceImpl extends ServiceImpl<RecordOptionDao, RecordOption> implements RecordOptionService {


    @Autowired
    RecordOptionDao recordOptionDao;

    @Autowired
    RecordProblemDao recordProblemDao;

    @Transactional
    @Override
    public void batchAddOrUpdateOptionsDto(List<BatchAddOrUpdateOptionsDto> list, Integer createUser, Long bindProblem) {
        //先得到该问题所有选项
        List<RecordOption> bindOptions = recordOptionDao.queryOptionsByProblemIds(Arrays.asList(bindProblem));
        //按照选项id分组
        Map<Integer, RecordOption> optionMap = bindOptions.stream().collect(Collectors.toMap(RecordOption::getId, Function.identity()));
        List<RecordOption> recordOptions = new ArrayList<>();
        recordOptions = list.stream().map((item) -> {
            RecordOption recordOption = new RecordOption();
            if (item.getId() != null) {//表示修改
                //根据id得到该选项
                RecordOption option = optionMap.remove(item.getId());
                BizAssertUtils.notNull(option, "该选项不存在");
                //校验绑定的问题是否改变
                BizAssertUtils.isTrue(bindProblem.equals(option.getBindProblem()), "绑定的问题不允许修改");
                recordOption.setId(item.getId());
                recordOption.setUpdateUserId(createUser);
                recordOption.setUpdateTime(LocalDateTime.now());
            } else {
                recordOption.setCreateUserId(createUser);
                recordOption.setCreateTime(LocalDateTime.now());
            }
            recordOption.setOptionOrder(item.getOptionOrder());
            recordOption.setBindProblem(bindProblem);
            recordOption.setDescription(item.getDescription());
            recordOption.setScore(item.getScore());
            return recordOption;
        }).collect(Collectors.toList());
        this.saveOrUpdateBatch(recordOptions);
        if (optionMap.size() != 0) {
            this.removeByIds(optionMap.values());//删除多余的选项
        }
    }

    @Transactional
    @Override
    public void batchRemoveOptionsDto(RemoveOptionsDto dto) {
        dto.getOptionsIds().forEach((item) -> {
            RecordOption option = this.getById(item);
            BizAssertUtils.notNull(option, "该选项不存在");
            BizAssertUtils.isTrue(option.getCreateUserId() == dto.getNurseId(), "当前登录用户不是该选项的创建者");
        });
        this.removeBatchByIds(dto.getOptionsIds());
    }

    @Override
    public List<RecordOptionDto> queryOptionsByProblemId(Integer problemId) {
        //List<RecordOption> recordOptions = recordOptionDao.queryOptionsByProblemIds(problemId);
        List<RecordOptionDto> list = new ArrayList<>();
//        if (recordOptions != null) {
//            list = recordOptions.stream().map((item) -> {
//                RecordOptionDto recordOptionDto = new RecordOptionDto();
//                recordOptionDto.setId(item.getId());
//                recordOptionDto.setOptionOrder(item.getOptionOrder());
//                recordOptionDto.setDescription(item.getDescription());
//                recordOptionDto.setScore(item.getScore());
//                return recordOptionDto;
//            }).collect(Collectors.toList());
//        }
        return list;
    }
}
