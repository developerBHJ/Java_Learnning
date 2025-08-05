package TreeMap;

import java.util.Comparator;
import java.util.HashMap;
import java.util.TreeMap;

public class TreeMapDemo {

    public static void main(String[] args) {
//        test();
        test2();
    }

    /*
    TreeMap简单应用
    需求：
    键：学生
    值：籍贯
    要求：按照学生年龄升序排序，年龄一样按照名称排序，同姓名同年龄视为同一个学生
     */
    public static void test(){
        TreeMap<Student,String> treeMap = new TreeMap<>();
        Student student = new Student("张三",20);
        Student student1 = new Student("李四",18);
        Student student2 = new Student("王五",22);
        treeMap.put(student,"山西");
        treeMap.put(student1,"江西");
        treeMap.put(student2,"上海");
        System.out.println(treeMap);
    }

    /*
    需求：
    给定一个字符串："djajjskkdsdhasjdsalkdjlskhfhf"
    统计字符串中每个字符出现的次数，并按照以下格式输出：
    输出结果："a(5)b(4)c(3)d(2)e(1)"
     */
    public static void test2(){
        // 利用集合进行统计
        // 如果不需要对结果进行排序，默认使用HashMap
        // 如果需要对结果进行排序，使用TreeMap
        String str = "djajjskkdsdhasjdsalkdjlskhfhf";
        HashMap<Character,Integer> hashMap = new HashMap<>();

        for (int i = 0; i < str.length();i ++){
            Character c = str.charAt(i);
            if (hashMap.containsKey(c)){
                int count = hashMap.get(c);
                count ++;
                hashMap.put(c,count);
            }else{
                hashMap.put(c,1);
            }
        }
        System.out.println(hashMap);
        // 按照指定格式输出
        StringBuilder tempStr = new StringBuilder();
        hashMap.forEach((value,count) -> tempStr.append(value).append("(").append(count).append(")"));
        System.out.println("排序之前的结果：" + tempStr);
        // 排序
        Comparator<Character> comparator = (s1,s2) -> {
            int compare = hashMap.get(s2).compareTo(hashMap.get(s1));
            return compare != 0 ? compare : s1.compareTo(s2);
        };
        TreeMap<Character,Integer> sortedMap = new TreeMap<>(comparator);
        sortedMap.putAll(hashMap);
        // 按照指定格式输出
        StringBuilder tempStr1 = new StringBuilder();
        sortedMap.forEach((value,count) -> tempStr1.append(value).append("(").append(count).append(")"));
        System.out.println("排序之后的结果：" + tempStr1);
    }
}
