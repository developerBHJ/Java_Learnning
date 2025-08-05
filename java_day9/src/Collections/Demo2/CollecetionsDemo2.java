package Collections.Demo2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

/*
集合综合练习 - 自动点名器
规则：
1、班级里有N个学生，实现随机点名
2、要求70%的概率随机到男生 %30的概率随机到女生
 */
public class CollecetionsDemo2 {
    public static void main(String[] args) {
        test();
    }

    private static void test(){
        ArrayList<Student> list = new ArrayList<>();
        Student student = new Student("李军",20,1);
        Student student1 = new Student("王艳",21,2);
        Student student2 = new Student("何燕妮",20,2);
        Student student3 = new Student("邓昊",20,1);
        Student student4 = new Student("罗燕",20,2);
        Student student5 = new Student("王小燕",21,2);
        Student student6 = new Student("王军",20,1);
        Student student7 = new Student("李刚",22,1);
        list.add(student);
        list.add(student1);
        list.add(student2);
        list.add(student3);
        list.add(student4);
        list.add(student5);
        list.add(student6);
        list.add(student7);
        ArrayList<Integer> probility = new ArrayList<>();
        Collections.addAll(probility,1,1,1,1,1,1,1);
        Collections.addAll(probility,0,0,0);
        // 打乱集合中的顺序
        Collections.shuffle(probility);

        Random random = new Random();
        int index = random.nextInt(probility.toArray().length);
        int gender = probility.get(index);
        System.out.println("点到的学生性别：" + gender);
        ArrayList<Student> manList = new ArrayList<>();
        ArrayList<Student> femalList = new ArrayList<>();
        for (Student s: list){
            if (s.getGender() == 2){
                femalList.add(s);
            }else{
                manList.add(s);
            }
        }
        System.out.println(manList);
        System.out.println(femalList);
        if (gender == 1){// 男生
            int boyIndex = random.nextInt(manList.toArray().length);
            Student boy = manList.get(boyIndex);
            System.out.println(boy.toString());
        }else {// 女生
            int girlIndex = random.nextInt(femalList.toArray().length);
            Student girl = femalList.get(girlIndex);
            System.out.println(girl.toString());
        }
    }
}
