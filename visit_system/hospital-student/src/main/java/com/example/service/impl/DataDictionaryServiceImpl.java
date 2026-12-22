package com.example.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.common.DataDictionaryTypeEnum;
import com.example.dto.dataDictionaryDto.AddOrUpdateDictionaryDto;
import com.example.dto.dataDictionaryDto.DataDictionaryDto;
import com.example.dto.dataDictionaryDto.DictionaryTypeDto;
import com.example.dto.dataDictionaryDto.UpdateDictionaryValidDto;
import com.example.exception.BizAssertUtils;
import com.example.exception.BusinessException;
import com.example.mapper.DataDictionaryDao;
import com.example.pojo.DataDictionary;
import com.example.service.DataDictionaryService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author cyl
 * @since 2023年02月07日
 */
@Service
public class DataDictionaryServiceImpl extends ServiceImpl<DataDictionaryDao, DataDictionary> implements DataDictionaryService {

    @Autowired
    DataDictionaryDao dataDictionaryDao;

    @Override
    public List<DictionaryTypeDto> getAllDictionaryType() {
        DataDictionaryTypeEnum[] values = DataDictionaryTypeEnum.values();
        List<DictionaryTypeDto> list = new ArrayList<>();
        for (DataDictionaryTypeEnum value : values) {
            DictionaryTypeDto dictionaryTypeDto = new DictionaryTypeDto();
            dictionaryTypeDto.setCode(value.getCode());
            dictionaryTypeDto.setMessage(value.getMessage());
            list.add(dictionaryTypeDto);
        }
        return list;
    }

    @Override
    public List<DataDictionary> getDictionaryByType(String type) {
        LambdaQueryWrapper<DataDictionary> lqw = new LambdaQueryWrapper<>();
        lqw.eq(DataDictionary::getValid, 1);
        lqw.eq(DataDictionary::getTypeCode, type);
        return dataDictionaryDao.selectList(lqw);
    }

    @Override
    public String getDesc(String type, String code) {
        DataDictionary dataDictionary = dataDictionaryDao.selectOne(Wrappers.lambdaQuery(DataDictionary.class)
                .eq(DataDictionary::getTypeCode, type).eq(DataDictionary::getCode, code));
        if (dataDictionary != null) return dataDictionary.getDesc();
        return null;
    }

    @Override
    public void addOrUpdateDataDictionary(AddOrUpdateDictionaryDto dictionaryDto) {
        //todo 是否需要验证当前用户权限？
        DataDictionary dictionary = new DataDictionary();
        if (dictionaryDto.getId() != null) {//修改
            //得到该数据
            DataDictionary byId = this.getById(dictionaryDto.getId());
            BizAssertUtils.notNull(byId, "该字典项不存在");
            BizAssertUtils.isTrue(dictionaryDto.getTypeCode().equals(byId.getTypeCode()), "字典类型不能修改");
            BeanUtils.copyProperties(dictionaryDto, byId);
        } else {//新增
            BeanUtils.copyProperties(dictionaryDto, dictionary);
            //拼接字典项code
            //根据字典类型code查到该类型的集合
            List<DataDictionary> dictionaries = dataDictionaryDao.queryDictionarysByTypeCode(dictionaryDto.getTypeCode());
            //最大的code
            String targetCode = "";
            if (dictionaries != null) {
                targetCode = dictionaries.get(0).getCode();
                for (int i = 1; i < dictionaries.size(); i++) {
                    if (dictionaries.get(i).getCode().compareTo(targetCode) < 0) {
                        targetCode = dictionaries.get(i).getCode();
                    }
                }
                Integer code = Integer.parseInt(targetCode) + 1;
                //新的code
                String format = String.format("%06d", code);
                dictionary.setCode(format);
            } else {
                BusinessException.throwIt("该字典类型不存在");
            }
        }
        this.saveOrUpdate(dictionary);
    }

    @Override
    public Boolean updateDictionaryValid(UpdateDictionaryValidDto validDto) {
        DataDictionary byId = this.getById(validDto.getId());
        Boolean temp = !validDto.getValid();
        BizAssertUtils.isFalse(byId.getValid() == temp, "状态未变更");
        dataDictionaryDao.updateDictionaryValid(validDto.getId(), temp);
        return temp;
    }

    @Override
    public void deleteDataDictionary(Integer id) {
        //校验该字典项是否被停用
        DataDictionary byId = this.getById(id);
        BizAssertUtils.isTrue(byId.getValid(), "该字典项未停用不能删除");
        this.removeById(id);
    }

    @Override
    public List<DataDictionaryDto> getAllDictionary() {
        List<DataDictionary> list = this.list();
        List<DataDictionaryDto> dataDictionaryDtos = new ArrayList<>();
        if (list != null) {
            dataDictionaryDtos = list.stream().map((item) -> {
                DataDictionaryDto dictionaryDto = new DataDictionaryDto();
                dictionaryDto.setCode(item.getCode());
                dictionaryDto.setDesc(item.getDesc());
                dictionaryDto.setValid(item.getValid());
                dictionaryDto.setParentId(item.getParentId());
                dictionaryDto.setId(item.getId());
                dictionaryDto.setTypeCode(item.getTypeCode());
                return dictionaryDto;
            }).collect(Collectors.toList());
        }
        return dataDictionaryDtos;
    }
}
