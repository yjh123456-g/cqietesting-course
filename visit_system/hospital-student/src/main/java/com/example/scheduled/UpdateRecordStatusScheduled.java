package com.example.scheduled;

import com.example.mapper.RecordFollowUpDao;
import com.example.pojo.RecordFollowUp;
import com.example.service.RecordFollowUpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @Author caishan
 * @Data 2023/4/20 16:27
 * @Description 定时修改随访记录失效状态定时任务
 */


@Component
@Slf4j
public class UpdateRecordStatusScheduled {

    @Autowired
    RecordFollowUpDao recordFollowUpDao;

    @Autowired
    RecordFollowUpService recordFollowUpService;

    @Scheduled(cron = "0 0 10,14,16 * * ?")//每天上午10点，下午2点，4点
    public void updateRecordStatusScheduled() {
        List<RecordFollowUp> recordList = recordFollowUpDao.findRecordByNowDateAndStatus("002001", LocalDateTime.now());
        if (!CollectionUtils.isEmpty(recordList)) {
            recordList.forEach(item -> item.setStatus("002003"));
            recordFollowUpService.updateBatchById(recordList);
            log.info("修改随访记录状态定时任务执行条数{}", recordList.size());
        }
    }
}
