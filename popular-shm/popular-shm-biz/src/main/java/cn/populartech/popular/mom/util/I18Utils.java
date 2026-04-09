package cn.populartech.popular.mom.util;

import cn.populartech.popular.mom.mapper.I18.I18Mapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.util.List;
import java.util.Map;

@Component
public class I18Utils {


    private static I18Mapper i18Mapper;

    @Autowired
    private I18Mapper i18MapperLocal;

    @PostConstruct
    public void init() {
        // 在这个方法中，所有依赖都已注入，可以将实例赋值给静态变量
        i18Mapper = this.i18MapperLocal;
    }

    public static Map getMessageI18Info(String messageCode){
        List<Map> list = i18Mapper.getMessageI18Info(messageCode);
        if(null !=list && list.size()>0){
            return list.get(0);
        }
        return null;
    }
}
