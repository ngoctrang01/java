package cn.populartech.popular.mom.service.impl;

import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.dto.DefectRecordDto;
import cn.populartech.popular.mom.dto.OrderWorkDto;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.entity.ProcessDefectInfoEntity;
import cn.populartech.popular.mom.mapper.ProcessDefectInfoMapper;
import cn.populartech.popular.mom.service.ProcessDefectInfoService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 制程不良信息表
 *
 * @author popular
 * @date 2025-12-18 15:41:41
 */
@Service
public class ProcessDefectInfoServiceImpl extends ServiceImpl<ProcessDefectInfoMapper, ProcessDefectInfoEntity> implements ProcessDefectInfoService {
    @Override
    public List<Map> getDefectByProcessId(OrderWorkDto orderWorkDto) {
        List<Map>  defectList =  baseMapper.getDefectByProcessId(orderWorkDto.getProcessId());
        String effectiveDate   = orderWorkDto.getEffectiveDate();
        long shift = orderWorkDto.getShiftId();
        long stageId = orderWorkDto.getStageId();
        if(null != defectList && !defectList.isEmpty()){
                for(Map map : defectList){
                    long defectId = Long.parseLong(map.get("defectId").toString());
                    Map paramMap = new HashMap();
                    paramMap.put("defectId", defectId);
                    paramMap.put("effectiveDate", effectiveDate);
                    paramMap.put("shiftId", shift);
                    paramMap.put("stageId", stageId);
                    int count = baseMapper.getDefectCount(paramMap);
                    map.put("count", count);
                }
        }
        return defectList;
    }

    @Override
    public void addDefect(DefectRecordDto dto) {
        PopularUser user = SecurityUtils.getUser();
        dto.setCreateBy(user.getUsername());
        dto.setCreateTime(LocalDateTime.now());
        baseMapper.addDefect(dto);
    }

    @Override
    public void deleteDefect(DefectRecordDto dto) {
       List<Map> list =  baseMapper.getDefctList(dto);
       if(null != list && !list.isEmpty()){
           long recordId = Long.parseLong(list.get(0).get("recordId").toString());
           baseMapper.deleteDefect(recordId);
       }
    }
}