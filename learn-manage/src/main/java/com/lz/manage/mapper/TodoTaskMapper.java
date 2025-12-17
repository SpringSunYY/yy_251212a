package com.lz.manage.mapper;

import java.util.List;
import com.lz.manage.model.domain.TodoTask;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * 待办事项Mapper接口
 * 
 * @author ruoyi
 * @date 2025-12-17
 */
public interface TodoTaskMapper extends BaseMapper<TodoTask>
{
    /**
     * 查询待办事项
     * 
     * @param id 待办事项主键
     * @return 待办事项
     */
    public TodoTask selectTodoTaskById(Long id);

    /**
     * 查询待办事项列表
     * 
     * @param todoTask 待办事项
     * @return 待办事项集合
     */
    public List<TodoTask> selectTodoTaskList(TodoTask todoTask);

    /**
     * 新增待办事项
     * 
     * @param todoTask 待办事项
     * @return 结果
     */
    public int insertTodoTask(TodoTask todoTask);

    /**
     * 修改待办事项
     * 
     * @param todoTask 待办事项
     * @return 结果
     */
    public int updateTodoTask(TodoTask todoTask);

    /**
     * 删除待办事项
     * 
     * @param id 待办事项主键
     * @return 结果
     */
    public int deleteTodoTaskById(Long id);

    /**
     * 批量删除待办事项
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTodoTaskByIds(Long[] ids);
}
