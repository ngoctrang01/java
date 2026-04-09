package cn.populartech.popular.mom.mapper;


import cn.populartech.popular.mom.entity.SysStudent;
import org.apache.ibatis.annotations.Mapper;


import java.util.List;

@Mapper
public interface SysStudentMapper {
    List<SysStudent> getAllStudent();
}
