package SetDemo;

public class HashSetDemo {

    public static void main(String[] args) {
        Student student = new Student("小王",20);
        Student student1 = new Student("小王",22);
        System.out.println(student.hashCode());// 1289479439
        System.out.println(student1.hashCode());// 6738746
        // 如果没有重写hashCode方法，不同对象计算出的hash值是不同的
        // 如果已经重写了hashCode方法，不同对象只要属性值一样，hash值是一样的
        Student student2 = new Student("小王",20);
        System.out.println(student.hashCode());
        System.out.println(student2.hashCode());


        System.out.println("abc".hashCode());// 96354
        System.out.println("acD".hashCode());// 96354
    }
}
