package cn.populartech.popular.mom.service;

import cn.populartech.popular.mom.dto.DefectRecordDto;
import cn.populartech.popular.mom.dto.OrderWorkDto;
import com.baomidou.mybatisplus.extension.service.IService;
import cn.populartech.popular.mom.entity.ProcessDefectInfoEntity;

import java.util.List;
import java.util.Map;

public interface ProcessDefectInfoService extends IService<ProcessDefectInfoEntity> {
        List<Map> getDefectByProcessId(OrderWorkDto orderWorkDto);

        void addDefect(DefectRecordDto dto);

        void deleteDefect(DefectRecordDto dto);
}