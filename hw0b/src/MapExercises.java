import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MapExercises {
    /** Returns a map from every lower case letter to the number corresponding to that letter, where 'a' is
     * 1, 'b' is 2, 'c' is 3, ..., 'z' is 26.
     * 中文：返回小写字母到编号的映射，例如 'a' -> 1, 'b' -> 2, ..., 'z' -> 26。
     */
    public static Map<Character, Integer> letterToNum() {
        // TODO: Fill in this function.
        // 中文：Map<Character, Integer> 对应 C++ 里的 map/unordered_map<char, int> 使用场景。
        Map<Character,Integer>map_teb=new HashMap<>();
        for(char s='a';s<='z';s++)
        {
            map_teb.put(s,(int)(s-'a'+1));
        }

        return map_teb;
    }

    /** Returns a map from the integers in the list to their squares. For example, if the input list
     *  is [1, 3, 6, 7], the returned map goes from 1 to 1, 3 to 9, 6 to 36, and 7 to 49.
     *  中文：返回从整数到其平方的映射。
     */
    public static Map<Integer, Integer> squares(List<Integer> nums) {
        // TODO: Fill in this function.
        // 中文：对每个数字调用 map.put(num, num * num) 一类操作。
        Map<Integer,Integer>map_s=new HashMap<>();
    for(int x:nums)
    map_s.put(x,x*x);


        return map_s;
    }

    /** Returns a map of the counts of all words that appear in a list of words.
     *  中文：统计列表中每个单词出现的次数。
     */
    public static Map<String, Integer> countWords(List<String> words) {
        // TODO: Fill in this function.
        // 中文：这是 Project 2 之前很重要的 Map 练习。
        Map<String,Integer>map_cnt=new HashMap<>();
        for(String s:words) map_cnt.put(s,map_cnt.getOrDefault(s,0)+1);
        return map_cnt;
    }
}
