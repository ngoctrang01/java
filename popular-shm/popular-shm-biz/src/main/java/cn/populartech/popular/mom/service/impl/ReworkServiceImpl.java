package cn.populartech.popular.mom.service.impl;

import cn.populartech.popular.mom.VO.rework.ClearSnRelateReqVo;
import cn.populartech.popular.mom.VO.rework.GSnReworkRespVo;
import cn.populartech.popular.mom.entity.*;
import cn.populartech.popular.mom.enums.inspect.IsOrNo;
import cn.populartech.popular.mom.mapper.GSnKeypartsMapper;
import cn.populartech.popular.mom.mapper.GSnStatusMapper;
import cn.populartech.popular.mom.mapper.SysRouteDetailMapper;
import cn.populartech.popular.mom.service.GSnStatusService;
import cn.populartech.popular.mom.service.GSnTravelService;
import cn.populartech.popular.mom.service.ReWorkService;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReworkServiceImpl implements ReWorkService {

    @Autowired
    private GSnStatusService gSnStatusService;

    @Autowired
    private GSnStatusMapper gSnStatusMapper;

    @Autowired
    private GSnKeypartsMapper keypartsMapper;

    @Autowired
    private GSnTravelService gSnTravelService;

    @Autowired
    private SysRouteDetailMapper sysRouteDetailMapper;


    @Override
    public List<GSnReworkRespVo> getSnByLotNo(String lotNo) {
        //根据检验批号查出sn集合
        List<GSnStatus> gSnStatuses = gSnStatusService.lambdaQuery().eq(GSnStatus::getQcNo, lotNo).list();
        List<String> list = gSnStatuses.stream().map(GSnStatus::getSerialNumber).collect(Collectors.toList());
        //根据sn集合组装返回数据
        return gSnStatusMapper.getGSnReworkRespVoListBySnList(list);
    }

    @Override
    public List<GSnReworkRespVo> getSnByWorkOrder(String workOrder) {
        List<GSnStatus> gSnStatuses = gSnStatusService.lambdaQuery().eq(GSnStatus::getWorkOrder, workOrder).list();
        List<String> list = gSnStatuses.stream().map(GSnStatus::getSerialNumber).collect(Collectors.toList());
        return gSnStatusMapper.getGSnReworkRespVoListBySnList(list);
    }

    @Override
    public List<GSnReworkRespVo> getSnByPalletNo(String palletNo) {
        List<GSnStatus> gSnStatuses = gSnStatusService.lambdaQuery().eq(GSnStatus::getPalletNo, palletNo).list();
        List<String> list = gSnStatuses.stream().map(GSnStatus::getSerialNumber).collect(Collectors.toList());
        return gSnStatusMapper.getGSnReworkRespVoListBySnList(list);
    }

    @Override
    public List<GSnReworkRespVo> getSnByCartonNo(String cartonNo) {
        List<GSnStatus> gSnStatuses = gSnStatusService.lambdaQuery().eq(GSnStatus::getCartonNo, cartonNo).list();
        List<String> list = gSnStatuses.stream().map(GSnStatus::getSerialNumber).collect(Collectors.toList());
        return gSnStatusMapper.getGSnReworkRespVoListBySnList(list);
    }

    @Override
    public List<GSnReworkRespVo> getSnByBoxNo(String boxNo) {
        List<GSnStatus> gSnStatuses = gSnStatusService.lambdaQuery().eq(GSnStatus::getBoxNo, boxNo).list();
        List<String> list = gSnStatuses.stream().map(GSnStatus::getSerialNumber).collect(Collectors.toList());
        return gSnStatusMapper.getGSnReworkRespVoListBySnList(list);
    }

    @Override
    public List<GSnReworkRespVo> getSnByPanelNo(String panelNo) {
        List<GSnStatus> gSnStatuses = gSnStatusService.lambdaQuery().eq(GSnStatus::getPanelNo, panelNo).list();
        List<String> list = gSnStatuses.stream().map(GSnStatus::getSerialNumber).collect(Collectors.toList());
        return gSnStatusMapper.getGSnReworkRespVoListBySnList(list);
    }

    @Override
    public List<GSnReworkRespVo> getSnBySn(String sn) {
        List<GSnStatus> gSnStatuses = gSnStatusService.lambdaQuery().like(GSnStatus::getSerialNumber, sn).list();
        List<String> list = gSnStatuses.stream().map(GSnStatus::getSerialNumber).collect(Collectors.toList());
        return gSnStatusMapper.getGSnReworkRespVoListBySnList(list);
    }

    @Override
    public void clearInspectInfo(ClearSnRelateReqVo req) {
        //校验数据正确性
        this.checkClearInfoReq(req);
        //写入g_sn_travel
        List<GSnStatus> gSnStatuses = gSnStatusService.lambdaQuery().in(GSnStatus::getSerialNumber, req.getSnList()).list();
        List<GSnTravel> collect = gSnStatuses.stream().map(e -> {
            GSnTravel gSnTravel = new GSnTravel();
            gSnTravel.setPrintTime(LocalDateTime.now());
            BeanUtils.copyProperties(e, gSnTravel);
            return gSnTravel;
        }).collect(Collectors.toList());
        gSnTravelService.saveBatch(collect);
        //是新工单只能清除组装信息
        if (IsOrNo.YES.getCode().equals(req.getIsNewWorkOrder())) {
            gSnStatusService.lambdaUpdate()
                    .in(GSnStatus::getSerialNumber, req.getSnList())
                    .set(GSnStatus::getWorkOrder, req.getNewWorkOrderCode()).update();
        }
        //清除途程制程并更新下一制程
        if (req.getRouteId() != null && req.getProcessId() != null) {
            //找下一制程
            SysRouteDetail sysRouteDetail = sysRouteDetailMapper.selectOne(Wrappers.<SysRouteDetail>lambdaQuery()
                    .eq(SysRouteDetail::getRouteId, req.getRouteId())
                    .eq(SysRouteDetail::getProcessId, req.getProcessId()));
            gSnStatusService.lambdaUpdate()
                    .in(GSnStatus::getSerialNumber, req.getSnList())
                    .set(GSnStatus::getRouteId, req.getRouteId())
                    .set(GSnStatus::getProcessId, req.getProcessId())
                    .set(GSnStatus::getWipProcess, sysRouteDetail.getNextProcessId())
                    .set(GSnStatus::getNextProcess, sysRouteDetail.getNextProcessId())
                    .update();
        }
        //清除抽验信息，如有抽验信息的清除则不能清除包装
        if (IsOrNo.YES.getCode().equals(req.getIsClearLotNo())) {
            gSnStatusService.lambdaUpdate()
                    .in(GSnStatus::getSerialNumber, req.getSnList())
                    .set(GSnStatus::getQcNo, null)
                    .set(GSnStatus::getQcResult, null)
                    .update();
        }
        //清除包装
        if (req.getIsClearPackage() == 1) {
            //清除栈板 外箱 彩盒
            gSnStatusService.lambdaUpdate().in(GSnStatus::getSerialNumber, req.getSnList())
                    .set(GSnStatus::getPalletNo, null)
                    .set(GSnStatus::getCartonNo, null)
                    .set(GSnStatus::getBoxNo, null)
                    .update();
        }
        //清除栈板 外箱
        else if (req.getIsClearPackage() == 2) {
            gSnStatusService.lambdaUpdate().in(GSnStatus::getSerialNumber, req.getSnList())
                    .set(GSnStatus::getPalletNo, null)
                    .set(GSnStatus::getCartonNo, null)
                    .update();
        }
        //清除栈板
        else if (req.getIsClearPackage() == 3) {
            gSnStatusService.lambdaUpdate().in(GSnStatus::getSerialNumber, req.getSnList())
                    .set(GSnStatus::getPalletNo, null)
                    .update();
        }
        //清除组装
        if (IsOrNo.YES.getCode().equals(req.getIsClearKpSn())) {
            keypartsMapper.delete(Wrappers.<GSnKeyparts>lambdaQuery()
                    .in(GSnKeyparts::getSerialNumber, req.getSnList()));
        }
        gSnStatusService.lambdaUpdate().in(GSnStatus::getSerialNumber, req.getSnList())
                .set(GSnStatus::getReworkNo, req.getReworkNo()).update();
    }


    @Override
    public String addReworkCode() {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String startTime = dateTimeFormatter.format(LocalDateTime.of(now.toLocalDate(), LocalTime.MIN));
        String endTime = dateTimeFormatter.format(LocalDateTime.of(now.toLocalDate(), LocalTime.MAX));
        int size = gSnTravelService.lambdaQuery()
                .between(GSnTravel::getPrintTime, startTime, endTime).list().size();
        LocalDate now1 = LocalDate.now();
        DateTimeFormatter dateTimeFormatter1 = DateTimeFormatter.ofPattern("yyyyMMdd");
        String format = dateTimeFormatter1.format(now1);
        String formattedNumber;
            formattedNumber = String.format("%05d", size);
        return "RW" + format + formattedNumber;
    }

    private void checkClearInfoReq(ClearSnRelateReqVo req) {
        if (IsOrNo.YES.getCode().equals(req.getIsNewWorkOrder())) {
            req.setIsClearLotNo(IsOrNo.NO.getCode());
            req.setIsClearPackage(IsOrNo.NO.getCode());
            req.setRouteId(null);
            req.setProcessId(null);
        }
        if (IsOrNo.YES.getCode().equals(req.getIsClearLotNo())) {
            req.setIsClearPackage(IsOrNo.NO.getCode());
        }
    }
}
