package cn.populartech.popular.daemon.quartz.task;


import cn.populartech.popular.daemon.quartz.constants.PopularQuartzEnum;
import cn.populartech.popular.daemon.quartz.service.RestSquenceService;

import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Slf4j
@Component("checkOverTimeTask")
@RequiredArgsConstructor
public class ResetSequence {
	private final RestSquenceService restSquence;
	@SneakyThrows
	public String execute() {
		log.info(">>>>>>>>>>>>>>>>>>开始执行扫描ResetSequence......");
		int res = restSquence.restSquence();

		return PopularQuartzEnum.JOB_LOG_STATUS_SUCCESS.getType();
	}
}
