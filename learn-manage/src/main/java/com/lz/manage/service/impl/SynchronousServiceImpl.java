package com.lz.manage.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lz.common.annotation.DataScope;
import com.lz.common.core.domain.entity.SysUser;
import com.lz.common.exception.ServiceException;
import com.lz.common.utils.DateUtils;
import com.lz.common.utils.SecurityUtils;
import com.lz.common.utils.StringUtils;
import com.lz.common.utils.bean.BeanValidators;
import com.lz.common.utils.spring.SpringUtils;
import com.lz.manage.mapper.SynchronousMapper;
import com.lz.manage.model.domain.Synchronous;
import com.lz.manage.model.dto.synchronous.SynchronousQuery;
import com.lz.manage.model.vo.synchronous.SynchronousVo;
import com.lz.manage.service.ISynchronousService;
import com.lz.system.service.ISysUserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import javax.validation.Validator;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 同步信息Service业务层处理
 *
 * @author ruoyi
 * @date 2025-12-21
 */
@Service
public class SynchronousServiceImpl extends ServiceImpl<SynchronousMapper, Synchronous> implements ISynchronousService {
    private static final Logger log = LoggerFactory.getLogger(SynchronousServiceImpl.class);

    /**
     * 导入用户数据校验器
     */
    private static Validator validator;

    @Resource
    private SynchronousMapper synchronousMapper;


    @Resource
    private ISysUserService sysUserService;

    {
        validator = SpringUtils.getBean(Validator.class);
    }

    //region mybatis代码

    /**
     * 查询同步信息
     *
     * @param id 同步信息主键
     * @return 同步信息
     */
    @Override
    public Synchronous selectSynchronousById(Long id) {
        return synchronousMapper.selectSynchronousById(id);
    }

    /**
     * 查询同步信息列表
     *
     * @param synchronous 同步信息
     * @return 同步信息
     */
    @DataScope(deptAlias = "tb_synchronous", userAlias = "tb_synchronous")
    @Override
    public List<Synchronous> selectSynchronousList(Synchronous synchronous) {
        List<Synchronous> synchronousList = synchronousMapper.selectSynchronousList(synchronous);
        for (Synchronous info : synchronousList) {
            SysUser sysUser = sysUserService.selectUserById(info.getUserId());
            if (StringUtils.isNotNull(sysUser)) {
                info.setUserName(sysUser.getUserName());
            }
        }
        return synchronousList;
    }

    /**
     * 新增同步信息
     *
     * @param synchronous 同步信息
     * @return 结果
     */
    @Override
    public int insertSynchronous(Synchronous synchronous) {
        synchronous.setUserId(SecurityUtils.getUserId());
        synchronous.setCreateTime(DateUtils.getNowDate());
        return synchronousMapper.insertSynchronous(synchronous);
    }

    /**
     * 修改同步信息
     *
     * @param synchronous 同步信息
     * @return 结果
     */
    @Override
    public int updateSynchronous(Synchronous synchronous) {
        synchronous.setUpdateTime(DateUtils.getNowDate());
        return synchronousMapper.updateSynchronous(synchronous);
    }

    /**
     * 批量删除同步信息
     *
     * @param ids 需要删除的同步信息主键
     * @return 结果
     */
    @Override
    public int deleteSynchronousByIds(Long[] ids) {
        return synchronousMapper.deleteSynchronousByIds(ids);
    }

    /**
     * 删除同步信息信息
     *
     * @param id 同步信息主键
     * @return 结果
     */
    @Override
    public int deleteSynchronousById(Long id) {
        return synchronousMapper.deleteSynchronousById(id);
    }

    //endregion
    @Override
    public QueryWrapper<Synchronous> getQueryWrapper(SynchronousQuery synchronousQuery) {
        QueryWrapper<Synchronous> queryWrapper = new QueryWrapper<>();
        //如果不使用params可以删除
        Map<String, Object> params = synchronousQuery.getParams();
        if (StringUtils.isNull(params)) {
            params = new HashMap<>();
        }
        Long id = synchronousQuery.getId();
        queryWrapper.eq(StringUtils.isNotNull(id), "id", id);

        String name = synchronousQuery.getName();
        queryWrapper.like(StringUtils.isNotEmpty(name), "name", name);

        String content = synchronousQuery.getContent();
        queryWrapper.eq(StringUtils.isNotEmpty(content), "content", content);

        Date createTime = synchronousQuery.getCreateTime();
        queryWrapper.between(StringUtils.isNotNull(params.get("beginCreateTime")) && StringUtils.isNotNull(params.get("endCreateTime")), "create_time", params.get("beginCreateTime"), params.get("endCreateTime"));

        return queryWrapper;
    }

    @Override
    public List<SynchronousVo> convertVoList(List<Synchronous> synchronousList) {
        if (StringUtils.isEmpty(synchronousList)) {
            return Collections.emptyList();
        }
        return synchronousList.stream().map(SynchronousVo::objToVo).collect(Collectors.toList());
    }

    /**
     * 导入同步信息数据
     *
     * @param synchronousList 同步信息数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName        操作用户
     * @return 结果
     */
    @Override
    public String importSynchronousData(List<Synchronous> synchronousList, Boolean isUpdateSupport, String operName) {
        if (StringUtils.isNull(synchronousList) || synchronousList.size() == 0) {
            throw new ServiceException("导入同步信息数据不能为空！");
        }
        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        for (Synchronous synchronous : synchronousList) {
            try {
                // 验证是否存在这个同步信息
                Long id = synchronous.getId();
                Synchronous synchronousExist = null;
                if (StringUtils.isNotNull(id)) {
                    synchronousExist = synchronousMapper.selectSynchronousById(id);
                }
                if (StringUtils.isNull(synchronousExist)) {
                    BeanValidators.validateWithException(validator, synchronous);
                    synchronous.setCreateTime(DateUtils.getNowDate());
                    synchronousMapper.insertSynchronous(synchronous);
                    successNum++;
                    String idStr = StringUtils.isNotNull(id) ? id.toString() : "新记录";
                    successMsg.append("<br/>" + successNum + "、同步信息 " + idStr + " 导入成功");
                } else if (isUpdateSupport) {
                    BeanValidators.validateWithException(validator, synchronous);
                    synchronous.setUpdateTime(DateUtils.getNowDate());
                    synchronousMapper.updateSynchronous(synchronous);
                    successNum++;
                    successMsg.append("<br/>" + successNum + "、同步信息 " + id.toString() + " 更新成功");
                } else {
                    failureNum++;
                    String idStr = StringUtils.isNotNull(id) ? id.toString() : "未知";
                    failureMsg.append("<br/>" + failureNum + "、同步信息 " + idStr + " 已存在");
                }
            } catch (Exception e) {
                failureNum++;
                Long id = synchronous.getId();
                String idStr = StringUtils.isNotNull(id) ? id.toString() : "未知";
                String msg = "<br/>" + failureNum + "、同步信息 " + idStr + " 导入失败：";
                failureMsg.append(msg + e.getMessage());
                log.error(msg, e);
            }
        }
        if (failureNum > 0) {
            failureMsg.insert(0, "很抱歉，导入失败！共 " + failureNum + " 条数据格式不正确，错误如下：");
            throw new ServiceException(failureMsg.toString());
        } else {
            successMsg.insert(0, "恭喜您，数据已全部导入成功！共 " + successNum + " 条，数据如下：");
        }
        return successMsg.toString();
    }

}
