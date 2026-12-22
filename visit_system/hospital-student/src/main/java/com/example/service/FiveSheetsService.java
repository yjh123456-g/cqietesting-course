package com.example.service;

import com.example.dto.fiveSheetDto.AddFiveSheetDto;
import com.example.dto.fiveSheetDto.FiveSheetGroupDto;
import com.example.pojo.FiveSheets;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * <p>
 * 护士选中的自动生成的5条记录 服务类
 * </p>
 *
 * @author 作者
 * @since 2023年03月26日
 */
public interface FiveSheetsService extends IService<FiveSheets> {

    void addFiveSheet(AddFiveSheetDto dto);

    List<FiveSheetGroupDto> findFiveSheet(Integer userId);
}
