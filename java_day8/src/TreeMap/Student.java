package TreeMap;
import java.util.Objects;

public class Student implements Comparable<Student> {

    private String name;
    private int age;

    public Student(){}

    public Student(String name, int age){
        this.name = name;
        this.age = age;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getAge() {
        return age;
    }

    public String toString(){
        return "Student{name= " + name + "age=" + age + "}";
    }

    @Override
    public int compareTo(Student o) {
        // 要求：按照学生年龄升序排序，年龄一样按照名称排序，同姓名同年龄视为同一个学生
        // this表示当前要添加的元素，o表示已存在红黑树中的元素

        // 返回值
        // 负数：表示当前要要添加的元素是小的，添加在 左边
        // 正数：表示当前要要添加的元素是大的，添加在 右边
        int i = this.getAge() - o.getAge();
        i = i == 0 ? this.getName().compareTo(o.getName()) : i;
        return i;
    }
}

