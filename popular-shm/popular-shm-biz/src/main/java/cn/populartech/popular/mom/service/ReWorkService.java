package cn.populartech.popular.mom.service;

import cn.populartech.popular.mom.VO.rework.ClearSnRelateReqVo;
import cn.populartech.popular.mom.VO.rework.GSnReworkRespVo;

import java.util.List;

public interface ReWorkService {
    List<GSnReworkRespVo> getSnByLotNo(String lotNo);

    List<GSnReworkRespVo> getSnByWorkOrder(String workOrder);

    List<GSnReworkRespVo> getSnByPalletNo(String palletNo);

    List<GSnReworkRespVo> getSnByCartonNo(String cartonNo);

    List<GSnReworkRespVo> getSnByBoxNo(String boxNo);

    List<GSnReworkRespVo> getSnByPanelNo(String panelNo);

    List<GSnReworkRespVo> getSnBySn(String sn);

    void clearInspectInfo(ClearSnRelateReqVo req);

    String addReworkCode();

}
