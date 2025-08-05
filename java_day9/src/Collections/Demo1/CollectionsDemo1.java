package Collections.Demo1;

import java.util.ArrayList;
import java.util.Random;

/*
集合综合练习 - 自动点名器
规则：
1、班级里有N个学生，实现随机点名
 */
public class CollectionsDemo1 {

    public static void main(String[] args) {
        ArrayList<Student> list = new ArrayList<>();
        Student student = new Student("李军",20);
        Student student1 = new Student("王艳",21);
        Student student2 = new Student("何燕妮",20);
        Student student3 = new Student("成龙",22);
        list.add(student);
        list.add(student1);
        list.add(student2);
        list.add(student3);
        Random random = new Random();
        int index = random.nextInt(list.toArray().length);
        System.out.println(list.get(index).getName());
    }
}
