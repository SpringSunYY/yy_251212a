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
public class TodoTaskEdit implements Serializable
{
    private static final long serialVersionUID = 1L;

    private Long id;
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
     * @param todoTaskEdit 编辑对象
     * @return TodoTask
     */
    public static TodoTask editToObj(TodoTaskEdit todoTaskEdit) {
        if (todoTaskEdit == null) {
            return null;
        }
        TodoTask todoTask = new TodoTask();
        BeanUtils.copyProperties(todoTaskEdit, todoTask);
        return todoTask;
    }
}
