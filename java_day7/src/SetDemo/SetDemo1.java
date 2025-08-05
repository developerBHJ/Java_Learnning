package SetDemo;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.function.Consumer;

/*
Set 集合的三大特点：
无序、不重复、无索引
Set的API基本跟Collection一致

Set的实现类：
HashSet: 无序、不重复、无索引
LinkedHashSet: 有序，不重复，无索引
TreeSet： 可排序，不重复 无索引
 */
public class SetDemo1 {

    public static void main(String[] args) {

        test1();
    }

    public static void test1(){
        Set<String> array = new HashSet<>();
        // set第一次添加元素，可以添加成功，返回 true
        boolean result = array.add("张三");
        System.out.println(result);
        // 如果当前元素已经在集合中，添加失败，返回 false
        boolean result1 = array.add("张三");
        System.out.println(result1);
        /// set中的元素是无序的
        array.add("李四");
        array.add("王五");
        array.add("王小二");
        System.out.println(array);

        // 迭代器，遍历
        Iterator<String> it = array.iterator();
        while (it.hasNext()){
            System.out.println(it.next());
        }

        // 增强 for循环
        for (String str: array){
            System.out.println(str);
        }

        // lembda表达式 遍历
        array.forEach(new Consumer<String>() {
            @Override
            public void accept(String s) {
                System.out.println(s);
            }
        });

        // lembda表达式 简写
        array.forEach(s -> System.out.println(s));
    }
}
