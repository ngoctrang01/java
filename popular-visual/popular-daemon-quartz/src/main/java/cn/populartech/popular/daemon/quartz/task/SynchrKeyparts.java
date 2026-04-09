package cn.populartech.popular.daemon.quartz.task;


import cn.populartech.popular.daemon.quartz.constants.PopularQuartzEnum;
import cn.populartech.popular.daemon.quartz.service.RestSquenceService;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component("SynchrKeyparts")
@RequiredArgsConstructor
public class SynchrKeyparts {
    private final RestSquenceService restSquence;
    @SneakyThrows
    public String execute() {
        log.info(">>>>>>>>>>>>>>>>>>SynchrKeyparts......");
        int res = restSquence.synchrKeyparts();

        return PopularQuartzEnum.JOB_LOG_STATUS_SUCCESS.getType();
    }

}
