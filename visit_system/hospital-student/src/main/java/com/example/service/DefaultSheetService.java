package com.example.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.dto.defaultSheetDto.DefaultSheetCreateDto;
import com.example.dto.defaultSheetDto.DefaultSheetFindByPageDto;
import com.example.dto.defaultSheetDto.DefaultSheetPageResultDto;
import com.example.pojo.DefaultSheet;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author 作者
 * @since 2023年04月20日
 */
public interface DefaultSheetService extends IService<DefaultSheet> {

    void createAssociations(DefaultSheetCreateDto dto);

    void deleteAssociations(Integer id);

    Page<DefaultSheetPageResultDto> findAssociationsByPage(DefaultSheetFindByPageDto dto);

    void updateAssociationsStatus(Integer id);
}
