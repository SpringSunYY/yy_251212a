package com.lz.manage.model.dto.todoTask;

import java.io.Serializable;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.beans.BeanUtils;
import com.lz.manage.model.domain.TodoTask;
/**
 * 待办事项Vo对象 tb_todo_task
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@Data
public class TodoTaskInsert implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 用户编号 */
    private Long userId;

    /** 待办标题 */
    private String title;

    /** 计划时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date planTime;

    /** 描述 */
    private String content;

    /** 优先级 */
    private String priority;

    /** 状态（0未完成 1完成） */
    private String status;

    /** 截止时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date dueTime;

    /**
     * 对象转封装类
     *
     * @param todoTaskInsert 插入对象
     * @return TodoTaskInsert
     */
    public static TodoTask insertToObj(TodoTaskInsert todoTaskInsert) {
        if (todoTaskInsert == null) {
            return null;
        }
        TodoTask todoTask = new TodoTask();
        BeanUtils.copyProperties(todoTaskInsert, todoTask);
        return todoTask;
    }
}
