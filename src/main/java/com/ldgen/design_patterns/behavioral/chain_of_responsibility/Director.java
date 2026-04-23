package com.ldgen.design_patterns.behavioral.chain_of_responsibility;

/**
 * 总监审批者（处理3-7天的请假）
 */
public class Director extends Approver {
    public Director(String name) {
        super(name);
    }

    @Override
    public void processRequest(LeaveRequest request) {
        if (request.getLeaveDays() > 3 && request.getLeaveDays() <= 7) {
            System.out.printf("总监[%s]审批了%s的请假申请，天数：%d天，原因：%s%n",
                    name, request.getEmployeeName(), request.getLeaveDays(), request.getReason());
        } else {
            System.out.printf("总监[%s]无权审批%d天假期，转交上级...%n",
                    name, request.getLeaveDays());
            if (nextApprover != null) {
                nextApprover.processRequest(request);
            }
        }
    }
}
