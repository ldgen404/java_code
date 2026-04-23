package com.ldgen.design_patterns.behavioral.chain_of_responsibility;

public class CEO extends Approver {
    public CEO(String name) {
        super(name);
    }

    @Override
    public void processRequest(LeaveRequest request) {
        if (request.getLeaveDays() > 7) {
            System.out.printf("CEO[%s]审批了%s的请假申请，天数：%d天，原因：%s%n",
                    name, request.getEmployeeName(), request.getLeaveDays(), request.getReason());
        } else {
            // 对于不符合条件的请求，可以拒绝或做其他处理
            System.out.printf("CEO[%s]驳回了%s的%d天请假申请，理由：不符合公司规定%n",
                    name, request.getEmployeeName(), request.getLeaveDays());
        }

        // CEO是最终审批者，不再向下传递
    }
}
