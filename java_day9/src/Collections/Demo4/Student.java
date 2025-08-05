package Collections.Demo4;

public class Student {

    private String name;
    private int age;
    // 性别：1 男 2 女
    private int gender;
    private int flag;

    public Student(){}

    public Student(String name,int age,int gender){
        this.name = name;
        this.age = age;
        this.gender = gender;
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

    public void setGender(int gender) {
        this.gender = gender;
    }

    public int getGender() {
        return gender;
    }

    public void setFlag(int flag) {
        this.flag = flag;
    }

    public int getFlag() {
        return flag;
    }

    public String toString(){
        return "Student: " + "name=" + getName() + "," + "age=" + getAge() + "," + "gender=" + getGender();
    }
}

