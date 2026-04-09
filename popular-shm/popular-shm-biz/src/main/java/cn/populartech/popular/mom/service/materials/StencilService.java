package cn.populartech.popular.mom.service.materials;

import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.mom.dto.materials.stencil.*;

import java.util.List;

public interface StencilService {

    R<StencilInfoResp> getStencilInfo(StencilInfoReq req);

    R stencilValid(StencilValidReq req);

    R<List<StencilListInfoResp>> stencilList(StencilListReq req);

    R<List<StencilInfoResp>> stencilProcess(StencilProcessReq req);
}
