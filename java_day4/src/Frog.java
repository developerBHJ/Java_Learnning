public class Frog extends Animal implements Swimming{

    @Override
    public void eat() {
        System.out.println("青蛙爱吃虫");
    }

    @Override
    public void swimming() {
        System.out.println("青蛙会蛙泳！");
    }
}
