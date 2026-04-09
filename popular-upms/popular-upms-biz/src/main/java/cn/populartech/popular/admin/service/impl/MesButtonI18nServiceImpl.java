package cn.populartech.popular.admin.service.impl;

import cn.hutool.core.util.StrUtil;
import cn.populartech.popular.admin.api.entity.MesButtonI18nEntity;

import cn.populartech.popular.admin.api.entity.SysAreaEntity;
import cn.populartech.popular.admin.api.entity.SysI18nEntity;
import cn.populartech.popular.admin.api.entity.SysTenant;
import cn.populartech.popular.admin.mapper.MesButtonI18nMapper;
import cn.populartech.popular.admin.service.MesButtonI18nService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.IService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * 按钮报错国际化
 *
 * @author popular
 * @date 2025-12-09 17:43:41
 */
@Service
public class MesButtonI18nServiceImpl extends ServiceImpl<MesButtonI18nMapper,MesButtonI18nEntity> implements MesButtonI18nService {
    @Override
    public Map listMap(String platform) {
        QueryWrapper<MesButtonI18nEntity> wrapper = Wrappers.query();
        wrapper.eq("platform", platform);
       // wrapper.ne("type","exception");
        List<MesButtonI18nEntity> sysI18nEntities = baseMapper.selectList(wrapper);
        HashMap<String, List<Map<String, String>>> stringListHashMap = new HashMap<>();
        List<Map<String, String>> zhCh = new ArrayList<>();
        List<Map<String, String>> en = new ArrayList<>();
        List<Map<String, String>> vn = new ArrayList<>();
        List<Map<String, String>> zhHant = new ArrayList<>();
        sysI18nEntities.forEach(item -> {
            HashMap<String, String> zhChMap = new HashMap<>();
            HashMap<String, String> enMap = new HashMap<>();
            HashMap<String, String> vnMap = new HashMap<>();
            HashMap<String, String> zhHandMap = new HashMap<>();
            zhChMap.put(item.getName(), item.getZhCn());
            enMap.put(item.getName(), item.getEn());
            vnMap.put(item.getName(), item.getVi());
            zhHandMap.put(item.getName(), item.getZhHant());
            zhCh.add(zhChMap);
            en.add(enMap);
            vn.add(vnMap);
            zhHant.add(zhHandMap);
        });
        stringListHashMap.put("zh-cn", zhCh);
        stringListHashMap.put("en", en);
        stringListHashMap.put("vi", vn);
        stringListHashMap.put("zh-Hant", zhHant);
        return stringListHashMap;
    }
}