package com.ldgen.design_patterns.behavioral.chain_of_responsibility;

/**
 * 客户端类 - 测试责任链模式
 */
public class LeaveApprovalSystem {
    public static void main(String[] args) {
        // 1. 创建审批者
        Approver groupLeader = new GroupLeader("张组长");
        Approver deptManager = new DepartmentManager("李经理");
        Approver director = new Director("王总监");
        Approver ceo = new CEO("赵总裁");
        // 2. 构建责任链
        groupLeader.setNextApprover(deptManager);
        deptManager.setNextApprover(director);
        director.setNextApprover(ceo);

        // 3. 创建不同的请假请求
        LeaveRequest request1 = new LeaveRequest("张三", 1, "感冒发烧");
        LeaveRequest request2 = new LeaveRequest("李四", 3, "参加婚礼");
        LeaveRequest request3 = new LeaveRequest("王五", 5, "家庭旅行");
        LeaveRequest request4 = new LeaveRequest("赵六", 10, "出国探亲");
        LeaveRequest request5 = new LeaveRequest("钱七", 1, "半天事假");

        // 4. 提交请求到责任链头
        System.out.println("===== 开始处理请假申请 =====");
        groupLeader.processRequest(request1);
        System.out.println("------------------------");
        groupLeader.processRequest(request2);
        System.out.println("------------------------");
        groupLeader.processRequest(request3);
        System.out.println("------------------------");
        groupLeader.processRequest(request4);
        System.out.println("------------------------");
        groupLeader.processRequest(request5);

    }
}
