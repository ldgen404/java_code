package com.ldgen.learn_algorithm.arrays;

public class TowSum {

    public int[] twoSum1(int[] nums , int target) {
        int n = nums.length;
        for(int i =0;i<n;i++){

        }
        return null;
    }

    public static void main(String[] args) {
        int[] input = {2,7,11,15};
        int[] input2 = {3, 1, 3};
        int target = 9;
        int target2 = 6;

        // 定义一个大数组，进行性能测试
        int[] input3 = new int[1000000];
        for (int i = 0; i < input3.length; i++)
            input3[i] = input3.length - i;

        int target3 = 567890;

        // 为了计算程序运行时间，开始计算和计算完成分别计时
        long startTime = System.currentTimeMillis();

        TowSum towSum = new TowSum();
        int[] output = towSum.twoSum1(input3, target3);

        long endTime = System.currentTimeMillis();

        System.out.println("程序运行时间：" + (endTime - startTime) + "ms");

        for (int index: output)
            System.out.print(index + "\t");
    }
}
