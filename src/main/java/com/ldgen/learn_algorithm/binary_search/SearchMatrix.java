package com.ldgen.learn_algorithm.binary_search;

/**
 * 在一堆有序的矩阵中查找某个元素
 * #74：
 */
public class SearchMatrix {
    public boolean searchMatrix(int[][] matrix, int target) {
        //先定义m和n
        int m = matrix.length;
        if (m == 0) return false;
        int n = matrix[0].length;

        //定义左右指针
        int left = 0;
        System.out.println("left: " + left);
        int right = m * n - 1;
        System.out.println("right: " + right);

        while (left <= right) {
            //计算中间位置
            int mid = (left + right) / 2;
            // 计算二维矩阵中对应的行列号，取出对应元素
            int midElement = matrix[mid / n][mid % n];

            // 判断中间元素与target的大小关系
            if (midElement < target)
                left = mid + 1;
            else if (midElement > target)
                right = mid - 1;
            else
                return true;
        }
        return false;
    }

    public static void main(String[] args) {
        int[][] matrix = {{1, 3, 5, 7}, {10, 11, 16, 20}, {23, 30, 34, 50}};
        int target = 10;
        SearchMatrix searchMatrix = new SearchMatrix();
        System.out.println(searchMatrix.searchMatrix(matrix, target));
    }
}
