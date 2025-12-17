package com.lz.manage.model.vo.todoTask;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.lz.manage.model.domain.TodoTask;
import lombok.Data;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;
import java.util.Date;

/**
 * 待办事项Vo对象 tb_todo_task
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@Data
public class TodoTaskVo implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 待办编号
     */
    private Long id;

    /**
     * 用户编号
     */
    private Long userId;
    private String userName;

    /**
     * 待办标题
     */
    private String title;

    /**
     * 计划时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date planTime;

    /**
     * 描述
     */
    private String content;

    /**
     * 优先级
     */
    private String priority;

    /**
     * 状态（0未完成 1完成）
     */
    private String status;

    /**
     * 截止时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date dueTime;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date createTime;

    /**
     * 更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date updateTime;


    /**
     * 对象转封装类
     *
     * @param todoTask TodoTask实体对象
     * @return TodoTaskVo
     */
    public static TodoTaskVo objToVo(TodoTask todoTask) {
        if (todoTask == null) {
            return null;
        }
        TodoTaskVo todoTaskVo = new TodoTaskVo();
        BeanUtils.copyProperties(todoTask, todoTaskVo);
        return todoTaskVo;
    }
}
