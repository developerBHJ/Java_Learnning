package Generic;

public class TaiDiDog extends Dog{

    public TaiDiDog() {

    }

    public TaiDiDog(String name,int age) {
        setName(name);
        setAge(age);
    }

    @Override
    public void eat() {
        System.out.println("一只" + getAge() + "岁" + "叫做" + getName() + "泰迪," + "正在吃狗粮");
    }
}
