package InterfaceDemo;

public class PingpangCoach extends Coach implements English{

    public PingpangCoach(){}

    public PingpangCoach(String name,int age,int gender){
        super(name, age, gender);
    }

    @Override
    public void teach() {
        System.out.println("乒乓球教练正在教运动员打乒乓球！");
    }

    @Override
    public void speakingEnglish() {
        System.out.println("乒乓球教练也会说英语！");
    }
}
