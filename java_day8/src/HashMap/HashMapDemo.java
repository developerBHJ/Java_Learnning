package HashMap;
import java.util.*;

public class HashMapDemo {

    public static void main(String[] args) {
//        test1();
        test2();
    }

    /*
    需求：创建一个hashMap集合：
    1、键是学生对象 Student,值是籍贯 Sting
    2、存储3个键值对元素并便利
    规则：同姓名，同年龄认为是同一个学生
     */
    public static void test1(){
        // 1、创建HashMap
        HashMap<Student,String> studentInfo = new HashMap<>();
        // 2、创建3个学生对象
        Student student = new Student("小明",18);
        Student student1 = new Student("小王",17);
        Student student2 = new Student("小张",18);
        Student student3 = new Student("小张",18);
        // 添加元素
        studentInfo.put(student,"江苏");
        studentInfo.put(student1,"新疆");
        studentInfo.put(student2,"黑龙江");
        studentInfo.put(student3,"山东");
        // 遍历集合
        Set<Student> keys = studentInfo.keySet();
        for (Student key: keys){
            String value = studentInfo.get(key);
            System.out.println(key.toString() + "的籍贯是：" + value);
        }

        System.out.println("-----------------第二种遍历：Entry------------------");
        Set<Map.Entry<Student,String>> entries = studentInfo.entrySet();
        for (Map.Entry<Student,String> entry: entries){
            Student st = entry.getKey();
            String value = entry.getValue();
            System.out.println(st.toString() + "的籍贯是：" + value);
        }

        System.out.println("-----------------第三种种遍历：forEach------------------");
        studentInfo.forEach((obj,value) -> System.out.println(obj.toString() + "的籍贯是：" + value));
    }

    /*
    统计投票人数
    需求：某班级一共80个学生，现在需组织秋游活动，班长提供了4个景点可供选择（A｜B｜C｜D）
    每个学生只能选择一个景点
    请统计出哪个景点想去的学生最多
     */
    public static void test2(){
        // 1、开始投票
        String[] titles = {"A","B","C","D"};
        ArrayList<String> arrayList = new ArrayList<>();
        Random random = new Random();
        for (int i =0;i < 80; i ++){
            int index = random.nextInt(titles.length);
            arrayList.add(titles[index]);
        }
        // 2、使用集合来统计投票数
        Map<String,Integer> countMap = new HashMap<>();
        for (String str: arrayList){
            if (countMap.containsKey(str)){
                int count = countMap.get(str);
                count ++;
                countMap.put(str,count);
            }else {
                countMap.put(str,1);
            }
        }
        System.out.println(countMap);
        // 3、遍历集合找到最大的投票数
        int max = 0;
        Set<Map.Entry<String,Integer>> entries = countMap.entrySet();
        for (Map.Entry<String,Integer> entry: entries){
            Integer value = entry.getValue();
            if (value > max){
                max = value;
            }
        }
        System.out.println("最多的景点票数是" + max);
        // 4、遍历集合找到最大投票数的景点
        for (Map.Entry<String,Integer> entry: entries){
            Integer value = entry.getValue();
            if (value == max){
                System.out.println("学生们最想去的景点是" + entry.getKey());
            }
        }
    }

}
