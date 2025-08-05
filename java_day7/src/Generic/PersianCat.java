package Generic;

public class PersianCat extends Cat{

    public PersianCat() {

    }

    public PersianCat(String name,int age) {
        setName(name);
        setAge(age);
    }

    @Override
    public void eat() {
        System.out.println("一只" + getAge() + "岁" + "叫做" + getName() + "波斯猫," + "正在吃小饼干");
    }
}
