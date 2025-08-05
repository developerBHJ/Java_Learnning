package InterfaceDemo;

public class BasketballCoach extends Coach{

    @Override
    public void teach() {
        System.out.println("篮球教练正在教运动员打篮球");
    }

    public BasketballCoach(){}

    public BasketballCoach(String name,int age,int gender){
        super(name, age, gender);
    }
}
