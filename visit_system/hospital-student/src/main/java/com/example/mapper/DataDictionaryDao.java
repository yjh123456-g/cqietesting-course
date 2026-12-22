package com.example.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.pojo.DataDictionary;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * <p>
 * Mapper 接口
 * </p>
 *
 * @author cyl
 * @since 2023年02月07日
 */
@Mapper
public interface DataDictionaryDao extends BaseMapper<DataDictionary> {

    /**
     * 根据字典类型code查到该类型的集合
     *
     * @param typeCode
     * @return
     */
    default List<DataDictionary> queryDictionarysByTypeCode(String typeCode) {
        LambdaQueryWrapper<DataDictionary> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(DataDictionary::getTypeCode, typeCode);
        return this.selectList(queryWrapper);
    }

    default List<DataDictionary> queryDictionarysByTypeCodeAndValid(String typeCode) {
        LambdaQueryWrapper<DataDictionary> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(DataDictionary::getTypeCode, typeCode).eq(DataDictionary::getValid, 1);
        return this.selectList(queryWrapper);
    }

    /**
     * 停用/启用数据字典项
     */
    default void updateDictionaryValid(Integer id, Boolean temp) {
        LambdaUpdateWrapper<DataDictionary> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.set(DataDictionary::getValid, temp).eq(DataDictionary::getId, id);
        this.update(null, updateWrapper);
    }
}
