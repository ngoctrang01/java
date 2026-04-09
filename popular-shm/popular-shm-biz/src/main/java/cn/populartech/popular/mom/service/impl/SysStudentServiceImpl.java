package cn.populartech.popular.mom.service.impl;

import cn.populartech.popular.mom.entity.SysStudent;
import cn.populartech.popular.mom.mapper.SysStudentMapper;
import cn.populartech.popular.mom.service.SysStudentService;
import org.checkerframework.checker.units.qual.A;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SysStudentServiceImpl implements SysStudentService {

    @Autowired
    private SysStudentMapper sysStudentMapper;


    @Override
    public List<SysStudent> getAllStudent() {
        List<SysStudent>  lsit =sysStudentMapper.getAllStudent();
        System.out.println(lsit.toString());
        return lsit;
    }
}
