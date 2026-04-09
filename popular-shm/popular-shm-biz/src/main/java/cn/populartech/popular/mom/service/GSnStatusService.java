package cn.populartech.popular.mom.service;

import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.mom.VO.gSnStatus.FinalApprovalBean;
import cn.populartech.popular.mom.VO.gSnStatus.FinalApprovalReqVo;
import cn.populartech.popular.mom.VO.gSnStatus.GSnStatusCodeInfoVo;
import cn.populartech.popular.mom.VO.gSnStatus.QuerySnStatusBean;
import cn.populartech.popular.mom.entity.GSnStatus;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 成品编号 服务类
 * </p>
 *
 * @author yzf
 * @since 2025-07-18
 */
public interface GSnStatusService extends IService<GSnStatus> {

    GSnStatusCodeInfoVo getCodeInfo(String code);

    void batchApproval(FinalApprovalReqVo req);

    R batchApproval1(FinalApprovalBean req) throws Exception;

    R getSnStatusByCondition(QuerySnStatusBean req);

    R submitRework(QuerySnStatusBean req);


}
