package cn.populartech.popular.mom.service.materials;

import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.mom.dto.materials.solder.*;

import java.util.List;

public interface MaterialsCommonService {

    /**
     * 辅料搜索
     * @param req
     * @return 料号集合
     */
    List<String> queryPartNoList(MaterialsSearchReq req);

    R<MaterialsSetupResp> getMaterialsSetupInfo(MaterialsSearchReq req);

    R  saveSetupInfo(MaterialsSetupReq req);

    R materialsProcess(MaterialSolderProcessReq req);

    R<List<MaterialSearchListResp>> materialsSearch(MaterialsSearchReq req);

    R<MaterialSolderStatusResp> materialsStatus(MaterialsSearchReq req);

    R<List<PdlineResp>> pdlineEnabledList();

    R<List<MaterialSolderProcessHistoryResp>> partProcessHtList(MaterialsSearchReq req);
}
