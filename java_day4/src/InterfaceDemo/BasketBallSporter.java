package InterfaceDemo;

public class BasketBallSporter extends Sporter{

    @Override
    public void study() {
        System.out.println("篮球运动员正在学习打篮球！");
    }

    public BasketBallSporter(){}

    public BasketBallSporter(String name,int age,int gender){
        super(name, age, gender);
    }
}
