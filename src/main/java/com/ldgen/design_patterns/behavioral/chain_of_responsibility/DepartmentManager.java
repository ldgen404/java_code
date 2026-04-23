package com.ldgen.design_patterns.behavioral.chain_of_responsibility;

public class DepartmentManager extends Approver {
    public DepartmentManager(String name) {
        super(name);
    }

    @Override
    public void processRequest(LeaveRequest request) {
        if (request.getLeaveDays() > 1 && request.getLeaveDays() <= 3) {
            System.out.printf("部门经理[%s]审批了%s的请假申请，天数：%d天，原因：%s%n",
                    name, request.getEmployeeName(), request.getLeaveDays(), request.getReason());
        } else {
            System.out.printf("部门经理[%s]无权审批%d天假期，转交上级...%n",
                    name, request.getLeaveDays());
            if (nextApprover != null) {
                nextApprover.processRequest(request);
            }
        }
    }
}
