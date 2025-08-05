package InterfaceDemo;

public class PingPangSporter extends Sporter implements English{

    @Override
    public void speakingEnglish() {
        System.out.println("乒乓球运动员会说英语！");
    }

    @Override
    public void study() {
        System.out.println("乒乓球运动员在学习打乒乓球！");
    }

    public PingPangSporter(){}

    public PingPangSporter(String name,int age,int gender){
        super(name, age, gender);
    }
}
