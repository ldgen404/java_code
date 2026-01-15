package com.ldgen.learn_algorithm.arrays;

import java.util.HashMap;

/**
 * 题目：
 * 给定一个整数数组 nums 和一个目标值 target，请你在该数组中找出和为目标值的那 两个 整数，并返回他们的数组下标。
 */
public class TowSum {

    public int[] twoSum1(int[] nums , int target) {
        int n = nums.length;
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i =0;i<n;i++){
            int thatNum = target - nums[i];
            if(map.containsKey(thatNum) && map.get(thatNum)!= i){
                return new int[]{i,map.get(thatNum)};
            }
            map.get(nums[i]);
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
