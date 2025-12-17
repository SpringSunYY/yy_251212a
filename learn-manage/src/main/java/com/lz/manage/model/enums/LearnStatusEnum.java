package com.lz.manage.model.enums;

import lombok.Getter;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * 学习状态 枚举
 * 对应字典类型：learn_status
 */
@Getter
public enum LearnStatusEnum {

    /** 进行中 */
    LEARN_STATUS_0("0", "进行中"),

    /** 已完成 */
    LEARN_STATUS_1("1", "已完成");

    private static final Map<String, LearnStatusEnum> VALUE_TO_ENUM = new HashMap<>();

    static {
        for (LearnStatusEnum item : values()) {
            VALUE_TO_ENUM.put(item.value, item);
        }
    }

    private final String value;
    private final String label;

    LearnStatusEnum(String value, String label) {
        this.value = value;
        this.label = label;
    }

    /**
     * 根据 value 获取对应的枚举对象
     *
     * @param value 枚举的值
     * @return 对应的枚举对象（Optional 包装）
     */
    public static Optional<LearnStatusEnum> getEnumByValue(String value) {
        if (value == null || value.isEmpty()) {
            return Optional.empty();
        }
        return Optional.ofNullable(VALUE_TO_ENUM.get(value));
    }
}
