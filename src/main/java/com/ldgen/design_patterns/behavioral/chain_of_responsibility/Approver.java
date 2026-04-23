package com.ldgen.design_patterns.behavioral.chain_of_responsibility;

/**
 * 抽象审批者类
 */
public abstract class Approver {
    protected String name;        // 审批者姓名
    protected Approver nextApprover; // 下一个审批者

    public Approver(String name) {
        this.name = name;
    }

    /**
     * 设置下一个审批者
     */
    public void setNextApprover(Approver nextApprover) {
        this.nextApprover = nextApprover;
    }

    /**
     * 处理请假请求
     */
    public abstract void processRequest(LeaveRequest request);
}
