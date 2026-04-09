package cn.populartech.popular.mom.controller.materials.solder;

import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.mom.dto.materials.solder.*;
import cn.populartech.popular.mom.service.materials.MaterialsCommonService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/materials/common")
@Tag(description = "materials", name = "辅料管理")
public class MaterialsCommonSearchController {

    @Autowired
    private MaterialsCommonService materialsCommonService;

    /**
     * 辅料搜索
     *
     * @return
     */
    @PostMapping("/partyNo/search")
    @Operation(summary = "料号查询", description = "料号查询")
    public R partyNoSearch(@RequestBody MaterialsSearchReq req) {
        return R.ok(materialsCommonService.queryPartNoList(req));
    }

    /**
     * 根据辅料号查询辅料设置信息
     *
     * @param req
     * @return 辅料设置信息
     */
    @PostMapping("/setupInfo")
    @Operation(summary = "辅料设置查询", description = "辅料设置查询")
    public R<MaterialsSetupResp> setupInfo(@RequestBody MaterialsSearchReq req) {
        return materialsCommonService.getMaterialsSetupInfo(req);
    }

    @PostMapping("/setupSave")
    @Operation(summary = "辅料设置保存", description = "辅料设置保存")
    public R setupSave(@RequestBody MaterialsSetupReq req) {
        return materialsCommonService.saveSetupInfo(req);
    }

    @PostMapping("/materialsProcess")
    @Operation(summary = "辅料执行", description = "辅料执行")
    public R materialsProcess(@RequestBody MaterialSolderProcessReq req) {
        return materialsCommonService.materialsProcess(req);
    }

    @PostMapping("/status")
    @Operation(summary = "辅料状态信息", description = "辅料状态信息")
    public R<MaterialSolderStatusResp> status(@RequestBody MaterialsSearchReq req) {
        return materialsCommonService.materialsStatus(req);
    }

    @PostMapping("/pdLineList")
    @Operation(summary = "生产线查询", description = "生产线查询")
    public R<List<PdlineResp>> pdLineList() {
        return materialsCommonService.pdlineEnabledList();
    }

    @PostMapping("/processInfo")
    @Operation(summary = "辅料历程查询", description = "辅料历程查询")
    public R<List<MaterialSolderProcessHistoryResp>> processInfo(@RequestBody MaterialsSearchReq req) {
        return materialsCommonService.partProcessHtList(req);
    }

    @PostMapping("/search")
    @Operation(summary = "辅料搜索", description = "辅料搜索")
    public R<List<MaterialSearchListResp>> search(@RequestBody MaterialsSearchReq req) {
        return materialsCommonService.materialsSearch(req);
    }
}
