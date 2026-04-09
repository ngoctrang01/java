package cn.populartech.popular.mom.service;


import cn.populartech.popular.common.core.util.R;

import cn.populartech.popular.mom.dto.InOutDto;
import org.springframework.web.bind.annotation.RequestBody;

public interface SHMInOutService {

    R createInOrder(@RequestBody InOutDto inOutDto);
}
