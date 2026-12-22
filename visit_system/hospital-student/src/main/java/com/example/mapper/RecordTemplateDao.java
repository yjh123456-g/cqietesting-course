package com.example.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.dto.recordTemplateDto.QueryTemplateByPageDto;
import com.example.pojo.RecordTemplate;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * <p>
 * 随访记录和问题关联表 Mapper 接口
 * </p>
 *
 * @author cyl
 * @since 2023年02月13日
 */
@Mapper
public interface RecordTemplateDao extends BaseMapper<RecordTemplate> {

    /**
     * 查看发布的问卷
     *
     * @return
     */
    default Page<RecordTemplate> queryTemplateByPage(QueryTemplateByPageDto dto) {
        Page<RecordTemplate> pageInfo = new Page<>(dto.getCurrentPage(), dto.getPageSize());
        LambdaQueryWrapper<RecordTemplate> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(dto.getNurseId() != null, RecordTemplate::getCreateUserId, dto.getNurseId())
                .like(dto.getTitle() != null && !"".equals(dto.getTitle()), RecordTemplate::getTitle, dto.getTitle())
                .eq(dto.getType() != null && !"".equals(dto.getType()), RecordTemplate::getType, dto.getType());
        return this.selectPage(pageInfo, queryWrapper);
    }

    @Select("select * from record_template where type=#{type} and status=#{status}")
    List<RecordTemplate> findByTypeAndStatus(String type, Boolean status);
}
