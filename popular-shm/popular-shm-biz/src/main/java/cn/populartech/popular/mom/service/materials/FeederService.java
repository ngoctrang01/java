package cn.populartech.popular.mom.service.materials;

import cn.populartech.popular.common.core.util.R;

import cn.populartech.popular.mom.dto.materials.feeder.*;

import java.util.List;

public interface FeederService {

    R<List<FeederInfoResp>> getFeederInfo(FeederQueryReq req);
    R<List<FeederInfoResp>> queryFeederInfo(FeederListReq req);

    R<List<FeederInfoResp>> getFeederMaintainInfo(FeederMaintainQueryReq req);

    R<List<FeederInfoResp>> feederProcess(FeederProcessReq req);

    R<List<FeederTypeResp>> feederTypeList();
}
