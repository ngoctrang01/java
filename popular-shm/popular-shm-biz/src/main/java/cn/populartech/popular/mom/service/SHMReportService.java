package cn.populartech.popular.mom.service;

import cn.populartech.popular.mom.dto.ReportQueryDto;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.util.Map;

public interface SHMReportService {
    Map getInStockReport(Page page,ReportQueryDto queryDto);

    Map getInStockArrearReport(Page page,ReportQueryDto queryDto);

    Map getDefectReport(Page page,ReportQueryDto queryDto);
}
