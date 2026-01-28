package com.ldgen.learn_algorithm.binary_search;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

/**
 * 给定一个包含n+1的整数数组中查找重复的数字，数组只可读，可知至少存在一个重复的整数。假设只有一个重复的整数，找出这个重复的数
 * #287：
 */
public class FindDuplicatedNumber {
    /**
     * 方法一：使用HashMap保存每个数出现的次数
     *
     * @param nums 给定的数组
     * @return 重复的数字
     */
    public int findDuplicate1(int[] nums) {
        HashMap<Integer, Integer> countMap = new HashMap<>();
        for (int num : nums) {
            //遍历当前num是否在map中出现过
//            if (countMap.containsKey(num)) {
//            return num;
            if (countMap.get(num) == null) {
                countMap.put(num, 1);
            } else
//                countMap.put(num, 1);
                return num;
        }
        return -1;
    }

    /**
     * 方法二：使用HashSet保存数据，判断是否出现过
     *
     * @param nums
     * @return
     */
    public int findDuplicate2(int[] nums) {
        HashSet<Integer> hashSet = new HashSet<>();
        for (int num : nums) {
            if (hashSet.contains(num)) {
                return num;
            } else
                hashSet.add(num);
        }
        return -1;
    }

    /**
     * 方法三：先排序，然后找相邻的相同元素
     *
     * @param nums
     * @return
     */
    public int findDuplicate(int[] nums) {
        Arrays.sort(nums);
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] == nums[i - 1])
                return nums[i];
        }
        return -1;

    }

    public static void main(String[] args) {
        int[] nums = {1, 3, 4, 2, 2};
        FindDuplicatedNumber findDuplicatedNumber = new FindDuplicatedNumber();
        System.out.println(findDuplicatedNumber.findDuplicate(nums));
    }
}
