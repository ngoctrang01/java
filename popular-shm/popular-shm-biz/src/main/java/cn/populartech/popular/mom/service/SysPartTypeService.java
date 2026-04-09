package cn.populartech.popular.mom.service;

import cn.hutool.core.lang.tree.Tree;
import cn.populartech.popular.mom.entity.SysPartTypeEntity;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;


public interface SysPartTypeService extends IService<SysPartTypeEntity> {

	List<SysPartTypeEntity> findPartTypeById(Long id);

	List<Tree<Long>> treePartType(Long parentId, String menuName);
}