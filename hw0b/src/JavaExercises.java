import edu.princeton.cs.algs4.In;

import java.util.ArrayList;
import java.util.List;

public class JavaExercises {

    /** Returns an array [1, 2, 3, 4, 5, 6].
     *  中文：返回一个内容为 [1, 2, 3, 4, 5, 6] 的 int 数组。
     */
    public static int[] makeDice() {
        // TODO: Fill in this function.
        // 中文：在这里创建并返回数组；注意 Java 数组是对象，变量保存的是引用。
        return new int[]{1,2,3,4,5,6};
    }

    /** Returns the order depending on the customer.
     *  If the customer is Ergun, return ["beyti", "pizza", "hamburger", "tea"].
     *  If the customer is Erik, return ["sushi", "pasta", "avocado", "coffee"].
     *  In any other case, return an empty String[] of size 3.
     *  中文：根据顾客姓名返回不同订单；其他姓名返回长度为 3 的空 String 数组。
     */
    public static String[] takeOrder(String customer) {
        // TODO: Fill in this function.
        // 中文：比较字符串内容时使用 .equals，不要用 == 比较逻辑值。
    if(customer.equals("Ergun")) {
        return new String[]{"beyti", "pizza", "hamburger", "tea"};
    }else if(customer.equals("Erik"))
    {
        return new String[]{"sushi","pasta","avocado","coffee"};
    }
        return new String[]{"","",""};
    }

    /** Returns the positive difference between the maximum element and minimum element of the given array.
     *  Assumes array is nonempty.
     *  中文：返回数组最大值和最小值的正差值；可以假设数组非空。
     */
    public static int findMinMax(int[] array) {
        // TODO: Fill in this function.
        // 中文：先扫数组找 min/max，再返回 max - min。
        int len=array.length;
        if(len==0)return 0;
        int max=0;
        int min=Integer.MAX_VALUE;
        for (int j : array) {
            max=Integer.max(max,j);
            min= Integer.min(min,j);
        }
    return max-min;
    }

    /**
      * Uses recursion to compute the hailstone sequence as a list of integers starting from an input number n.
      * Hailstone sequence is described as:
      *    - Pick a positive integer n as the start
      *        - If n is even, divide n by 2
      *        - If n is odd, multiply n by 3 and add 1
      *    - Continue this process until n is 1
      * 中文：递归计算 hailstone 序列，并把每一步放进 List<Integer>。
      * C++ 对照：List<Integer> 类似 vector<int> 的接口习惯，但 Java 容器保存的是对象引用。
      */
    public static List<Integer> hailstone(int n) {
        return hailstoneHelper(n, new ArrayList<>());
    }

    private static List<Integer> hailstoneHelper(int x, List<Integer> list) {
        // TODO: Fill in this function.
        // 中文：递归 helper 会不断修改同一个 list 引用，而不是复制整份 list。
        list.add(x);
        if(x==1)return list;
        int tmp;
        if(x%2==1)
        {
            tmp = 3 * x + 1;

        }else {
            tmp = x / 2;

        }
       return hailstoneHelper(tmp,list);

    }

}
