package cn.populartech.popular.mom.controller;

import cn.populartech.popular.common.security.annotation.Inner;
import cn.populartech.popular.mom.entity.SysStudent;
import cn.populartech.popular.mom.service.SysStudentService;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import org.hibernate.validator.constraints.ru.INN;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/sysStudent")
public class SysStudentController {

    @Autowired
    private SysStudentService sysStudentService;


    @PostMapping("/getAllStudent")
    @Inner(value = false)
    public List<SysStudent> getAllStudent(){
        return sysStudentService.getAllStudent();
    }

//    @PostMapping("/insertStudent")
//    public Map insertStudent(@RequestBody SysStudent sysStudent){
//        sysStudentService.insertStudent();
//        return null;
//    }


}
