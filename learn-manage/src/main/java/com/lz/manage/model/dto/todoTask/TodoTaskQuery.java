package com.lz.manage.model.dto.todoTask;

import java.util.Map;
import java.io.Serializable;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import org.springframework.beans.BeanUtils;
import com.baomidou.mybatisplus.annotation.TableField;
import com.lz.manage.model.domain.TodoTask;
/**
 * 待办事项Query对象 tb_todo_task
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@Data
public class TodoTaskQuery implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 待办编号 */
    private Long id;

    /** 待办标题 */
    private String title;

    /** 计划时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date planTime;

    /** 优先级 */
    private String priority;

    /** 状态（0未完成 1完成） */
    private String status;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date createTime;

    /** 更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date updateTime;

    /** 请求参数 */
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    @TableField(exist = false)
    private Map<String, Object> params;

    /**
     * 对象转封装类
     *
     * @param todoTaskQuery 查询对象
     * @return TodoTask
     */
    public static TodoTask queryToObj(TodoTaskQuery todoTaskQuery) {
        if (todoTaskQuery == null) {
            return null;
        }
        TodoTask todoTask = new TodoTask();
        BeanUtils.copyProperties(todoTaskQuery, todoTask);
        return todoTask;
    }
}
