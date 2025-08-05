import java.util.ArrayList;
import java.util.Scanner;

public class StudentSystem {

    String choose;
    private ArrayList<Student> list = new ArrayList<Student>(20);

    public void initSystem() {
        System.out.println("------------- 欢迎来到黑马学生管理系统 -------------");
        loop:
        while (true) {
            System.out.println("1:添加学生");
            System.out.println("2:删除学生");
            System.out.println("3:修改学生");
            System.out.println("4:查询学生");
            System.out.println("5:推出");
            System.out.println("请选择您需要的操作：");
            Scanner scanner = new Scanner(System.in);
            this.choose = scanner.next();
            switch (this.choose) {
                case "1" -> addStudent();
                case "2" -> deleteStudent();
                case "3" -> updateStudent();
                case "4" -> queryStudent();
                case "5" -> {
                    exist();
                    break loop;
                }
                default -> {
                    System.out.println("请选择正确的操作");
                }
            }
        }
    }

    /// 添加学生
    private void addStudent() {
        Student student = creatStudent();
        list.add(student);
        System.out.println("添加学生成功！");
    }

    /// 根据学生ID删除学生
    private void deleteStudent() {
        System.out.println("请输入您想删除的学生的ID：");
        Scanner scanner = new Scanner(System.in);
        String studentId = scanner.next();
        int index = getIndex(this.list, studentId);
        if (index >= 0) {
            list.remove(index);
            System.out.println("删除学生成功！");
        } else {
            System.out.println("学生不存在！");
        }
    }

    /// 根据学生ID更新学生信息
    private void updateStudent() {
        System.out.println("请输入您想修改学生的ID：");
        Scanner scanner = new Scanner(System.in);
        String studentId = scanner.next();
        int index = getIndex(this.list, studentId);
        if (index >= 0) {
            Student student = list.get(index);
            System.out.println("请输入学生姓名：");
            String studentName = scanner.next();
            student.setName(studentName);
            System.out.println("请输入学生年龄：");
            int studentAge = scanner.nextInt();
            student.setAge(studentAge);
            System.out.println("请输入学生家庭住址：");
            String studentAddress = scanner.next();
            student.setAddress(studentAddress);
        } else {
            System.out.println("学生不存在！");
        }
    }

    /// 查询学生
    private void queryStudent() {
        System.out.println("id" + "\t" + "姓名" + "\t" + "年龄" + "\t" + "家庭地址");
        for (int i = 0; i < list.toArray().length; i++) {
            Student student = list.get(i);
            System.out.println(student.getId() + "\t" + student.getName() + "\t" + student.getAge() + "\t" + student.getAddress());
        }
    }

    /// 退出
    private void exist() {
        System.out.println("退出");
    }

    /// 生成学生对象
    private Student creatStudent() {
        Student student = new Student();
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("请输入学生ID：");
            String studentId = scanner.next();
            boolean flag = contains(this.list, studentId);
            if (flag) {
                System.out.println("ID已经存在，请重新录入!");
            } else {
                student.setId(studentId);
                break;
            }
        }
        System.out.println("请输入学生姓名：");
        String studentName = scanner.next();
        student.setName(studentName);
        System.out.println("请输入学生年龄：");
        int studentAge = scanner.nextInt();
        student.setAge(studentAge);
        System.out.println("请输入学生家庭住址：");
        String studentAddress = scanner.next();
        student.setAddress(studentAddress);
        return student;
    }

    /// 根据ID判断是否已经在list里面
    private boolean contains(ArrayList<Student> list, String id) {
        for (int i = 0; i < list.toArray().length; i++) {
            Student student = list.get(i);
            String sId = student.getId();
            if (sId.equals(id)) {
                return true;
            }
        }
        return false;
    }

    /// 根据ID查询学生对象在list中的索引
    private int getIndex(ArrayList<Student> list, String id) {
        int index = -1;
        for (int i = 0; i < list.toArray().length; i++) {
            Student student = list.get(i);
            String sId = student.getId();
            if (sId.equals(id)) {
                index = i;
                break;
            }
        }
        return index;
    }
}
