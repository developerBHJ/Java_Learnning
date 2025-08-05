public class Dog extends Animal implements Swimming{

    @Override
    public void eat() {
        System.out.println("小狗爱吃骨头");
    }

    @Override
    public void swimming() {
        System.out.println("小狗也会游泳");
    }
}
