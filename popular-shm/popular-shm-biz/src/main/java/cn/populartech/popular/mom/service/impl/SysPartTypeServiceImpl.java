package cn.populartech.popular.mom.service.impl;

import cn.hutool.core.lang.tree.Tree;
import cn.hutool.core.lang.tree.TreeNode;
import cn.hutool.core.lang.tree.TreeUtil;
import cn.hutool.core.util.StrUtil;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.entity.SysPartTypeEntity;
import cn.populartech.popular.mom.mapper.SysPartTypeMapper;
import cn.populartech.popular.mom.service.SysPartTypeService;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import com.sun.istack.NotNull;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 料号类型表
 *
 * @author pig
 * @date 2023-12-05 15:19:56
 */
@Service
public class SysPartTypeServiceImpl extends ServiceImpl<SysPartTypeMapper, SysPartTypeEntity> implements SysPartTypeService {
	@Override
	public List<SysPartTypeEntity> findPartTypeById(Long id) {
		return baseMapper.listPartTypeById(id);
	}

	@Override
	public List<Tree<Long>> treePartType(Long parentId, String name) {
		PopularUser user = SecurityUtils.getUser();
		Long parent = parentId == null ? -1 : parentId;

		List<TreeNode<Long>> collect = baseMapper
				.selectList(Wrappers.<SysPartTypeEntity>lambdaQuery()
						.like(StrUtil.isNotBlank(name), SysPartTypeEntity::getName, name)
								.eq(SysPartTypeEntity::getTenantId, user.getTenantId())
						)
				.stream().map(getNodeFunction()).collect(Collectors.toList());

		// 模糊查询 不组装树结构 直接返回 表格方便编辑
		if (StrUtil.isNotBlank(name)) {
			return collect.stream().map(node -> {
				Tree<Long> tree = new Tree<>();
				tree.putAll(node.getExtra());
				BeanUtils.copyProperties(node, tree);
				return tree;
			}).collect(Collectors.toList());
		}

		return TreeUtil.build(collect, parent);
	}

	@NotNull
	private Function<SysPartTypeEntity, TreeNode<Long>> getNodeFunction() {
		return sysPartTypeEntity -> {
			TreeNode<Long> node = new TreeNode<>();
			node.setId(sysPartTypeEntity.getPartTypeId());
			node.setName(sysPartTypeEntity.getName());
			node.setWeight(sysPartTypeEntity.getPartTypeId());
			// 扩展属性
			Map<String, Object> extra = new HashMap<>();
			extra.put("code", sysPartTypeEntity.getCode());
			extra.put("createBy", sysPartTypeEntity.getCreateBy());
			extra.put("createTime", sysPartTypeEntity.getCreateTime());
			extra.put("updateBy", sysPartTypeEntity.getUpdateBy());
			extra.put("updateTime", sysPartTypeEntity.getUpdateTime());
			node.setParentId(sysPartTypeEntity.getParentId());
			node.setExtra(extra);
			return node;
		};
	}
}