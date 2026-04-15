package com.ldgen.learn_algorithm.binary_search;


/**
 * 实现一个对int数组的二分查找
 */
public class BinarySearch {

    public static int binarySearch(int[] a, int key) {
        // 定义初始查找范围，双指针
        int low = 0;
        int high = a.length - 1;

        // 排除特殊情况
        if (key < a[low] || key > a[high])
            return -1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (a[mid] < key)
                low = mid + 1;     // 取右半部分
            else if (a[mid] > key)
                high = mid - 1;
            else
                return mid;
        }

        return -1;
    }

    //递归实现二分查找，增加搜索的上下界作为参数
    public static int binarySearch(int[] a, int key, int fromIndex, int toIndex) {
        //基本判断，当其实位置大于结束位置的时候，直接返回-1.特殊情况超出最大最小值，直接返回-1；
        if (key < a[fromIndex] || key > a[toIndex] || fromIndex > toIndex) {
            return -1;

        }
        //计算中间位置
        int mid = (fromIndex + toIndex) / 2;
        System.out.println("mid: " + mid);

        //判断中间位置元素和key的大小关系，更改搜索分为，递归调用
        if (a[mid] < key) {
            // 取右半部分递归调用 因为Key大于中间位置的元素中间位置的元素，所以从mid+1开始搜索
            return binarySearch(a, key, mid + 1, toIndex);
        } else if (a[mid] > key) {
            // 取左半部分递归调用 因为Key小于中间位置的元素中间位置的元素，所以从mid+1开始搜索
            return binarySearch(a, key, fromIndex, mid - 1);
        } else
            return mid;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11};
        int key = 2;

        int index = binarySearch(arr, key);
        int index2 = binarySearch(arr, key, 0, arr.length - 1);
//        System.out.println(index);
        System.out.println(index2);
    }


}
