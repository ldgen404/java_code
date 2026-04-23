package com.ldgen.design_patterns.behavioral.chain_of_responsibility;

import lombok.Data;

/**
 * 请假请求类
 */
@Data
public class LeaveRequest {
    private String employeeName; // 员工姓名
    private int leaveDays;      // 请假天数
    private String reason;      // 请假原因

    public LeaveRequest(String employeeName, int leaveDays, String reason) {
        this.employeeName = employeeName;
        this.leaveDays = leaveDays;
        this.reason = reason;
    }

    @Override
    public String toString() {
        return "LeaveRequest{" +
                "employeeName='" + employeeName + '\'' +
                ", leaveDays=" + leaveDays +
                ", reason='" + reason + '\'' +
                '}';
    }
}
