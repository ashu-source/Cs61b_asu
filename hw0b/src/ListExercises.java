import java.util.HashSet;
import java.util.List;
import java.util.ArrayList;
import java.util.Set;

public class ListExercises {

    /** Returns the total sum in a list of integers.
     *  中文：返回整数列表中所有元素的总和。
     */
	public static int sum(List<Integer> L) {
        // TODO: Fill in this function.
        // 中文：可以用增强 for 循环遍历 List<Integer>。
        int t=0;
        for(int x:L){
            t+=x;
        }
        return t;
    }

    /** Returns a list containing the even numbers of the given list.
     *  中文：返回一个只包含原列表中偶数的新列表。
     */
    public static List<Integer> evens(List<Integer> L) {
        // TODO: Fill in this function.
        // 中文：不要修改输入列表；创建新 List 并把偶数加入进去。
        List<Integer> tmp=new ArrayList<>();
        for(int x:L)
            if(x%2==0)tmp.add(x);

        return tmp;
    }

    /** Returns a list containing the common item of the two given lists.
     *  中文：返回同时出现在两个列表中的元素。
     */
    public static List<Integer> common(List<Integer> L1, List<Integer> L2) {
        // TODO: Fill in this function.
        // 中文：先写出正确版本，再思考是否需要用 Set 优化查找。
        Set<Integer> hash = new HashSet<Integer>(L1);
        List<Integer> tmp=new ArrayList<>();
        for(int x:L2)
        {
            if(hash.contains(x)) {
                tmp.add(x);
            }
        }

        return tmp;
    }


    /** Returns the number of occurrences of the given character in a list of strings.
     *  中文：统计字符 c 在字符串列表中一共出现了多少次。
     */
    public static int countOccurrencesOfC(List<String> words, char c) {
        // TODO: Fill in this function.
        // 中文：外层遍历字符串，内层遍历每个字符串中的字符。
        int cnt=0;
        for(String x:words)
        {
            for(int i=0;i<x.length();i++)
            {
                char s=x.charAt(i);
                if(s==c)cnt++;
            }
        }
        return cnt;
    }
}
