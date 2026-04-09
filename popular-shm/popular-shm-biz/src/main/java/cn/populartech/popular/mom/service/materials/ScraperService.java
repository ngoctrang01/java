package cn.populartech.popular.mom.service.materials;

import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.mom.dto.materials.scraper.ScraperInfoResp;
import cn.populartech.popular.mom.dto.materials.scraper.ScraperListReq;
import cn.populartech.popular.mom.dto.materials.scraper.ScraperProcessReq;

import java.util.List;

public interface ScraperService {


    R<List<ScraperInfoResp>> scraperList(ScraperListReq req);

    R scraperValid(ScraperListReq req);

    R<List<ScraperInfoResp>> scraperProcess(ScraperProcessReq req);
}
