package Collections.Demo4;

import Collections.Demo3.ChineseNameGenerator;
import Collections.Demo3.Student;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Optional;
import java.util.Random;

/*
集合综合练习 - 自动点名器
规则：
1、班级里有N个学生，实现随机点名
2、要求70%的概率随机到男生 %30的概率随机到女生
3、被点到的学生不会再次被点到，如果所有学生都被点过了重新开始第二轮点名
4、每次被点的学生再次被点到的概率在原先的基础上降低一半
5、作弊：第三次点名一定是 张三
6、需要使用图形化展示出来
 */
public class CollectionsDemo4 {

    private static int count = 0;

    public static void main(String[] args) {
        while (count < 5){
            test();
        }
    }

    public static void test(){
        ArrayList<Student> list = ChineseNameGenerator.generateStudent(10, Optional.empty());
//        System.out.println(list);
        // 用来保存已被点到学生
        ArrayList<Student> tempList = new ArrayList<>();
        callStudent(list,tempList);
        tempList.clear();
    }

    private static void callStudent(ArrayList<Student> list, ArrayList<Student> tempList){
        count ++;
        System.out.println("--------------------------- 开始第" + count + "次点名----------------------------");
        ArrayList<Student> boyList = new ArrayList<>();
        ArrayList<Student> girlList = new ArrayList<>();
        ArrayList<Integer> probility = new ArrayList<>();
        for (int i = 0; i < list.toArray().length;i ++){
            Student student = list.get(i);
            if (student.getGender() == 1){
                boyList.add(student);
            }else {
                girlList.add(student);
            }
        }
        // 记录概率
        Collections.addAll(probility, 1, 1, 1, 1, 1, 1, 1);
        Collections.addAll(probility, 0, 0, 0);
        // 打乱集合排序
        Collections.shuffle(probility);
        while (tempList.toArray().length < list.toArray().length) {
            // 随机男生/女生
            Random random = new Random();
            int genderIndex = random.nextInt(probility.toArray().length);
            int gender = probility.get(genderIndex);
            if (gender == 1) {
                int boyIndex = random.nextInt(boyList.toArray().length);
                Student boy = boyList.get(boyIndex);
                if (!tempList.contains(boy)) {
                    System.out.println(boy.toString());
                    tempList.add(boy);
                }
            } else {
                int girlIndex = random.nextInt(girlList.toArray().length);
                Student girl = girlList.get(girlIndex);
                if (!tempList.contains(girl)) {
                    System.out.println(girl.toString());
                    tempList.add(girl);
                }
            }
        }
    }
}
