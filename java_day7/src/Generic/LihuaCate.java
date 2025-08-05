package Generic;

public class LihuaCate extends Cat{

    public LihuaCate() {

    }

    public LihuaCate(String name,int age) {
        setName(name);
        setAge(age);
    }

    @Override
    public void eat() {
        System.out.println("一只" + getAge() + "岁" + "叫做" + getName() + "狸花猫," + "正在吃小鱼干");
    }
}
