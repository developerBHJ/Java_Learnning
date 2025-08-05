package Generic;

public class HuskyDog extends Dog{

    public HuskyDog() {

    }

    public HuskyDog(String name,int age) {
        setName(name);
        setAge(age);
    }

    @Override
    public void eat() {
        System.out.println("一只" + getAge() + "岁" + "叫做" + getName() + "哈士奇," + "正在吃大骨头");
    }
}
