package cn.populartech.popular.daemon.quartz.service.impl;


import cn.populartech.popular.daemon.quartz.mapper.RestSquenceMapper;
import cn.populartech.popular.daemon.quartz.service.RestSquenceService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
@AllArgsConstructor
public class RestSquenceServiceImpl implements RestSquenceService {
	@Autowired
	private RestSquenceMapper restSquenceMapper;
	@Override
	public int restSquence() {
		restSquenceMapper.restSquence();
		return 0;
	}

	@Override
	@Transactional
	public int synchrKeyparts() {
		List<Map> list = restSquenceMapper.selectKeyParts();
		log.error("synchrKeyparts list size"+list.size() );
		if(null !=list && list.size()>0){
			for(Map map:list){
				map.put("systime", LocalDateTime.now());
			}
			restSquenceMapper.updateGsnkeyparts(list);
			restSquenceMapper.insertPartView(list);
		}
		return 0;
	}
}
