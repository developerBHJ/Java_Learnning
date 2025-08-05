import InterfaceDemo.BasketballCoach;
import InterfaceDemo.English;
import InterfaceDemo.PingPangSporter;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        animalTest();
        sporterTest();
        coachTest();
    }

    private static void animalTest(){
        Dog dog = new Dog();
        dog.eat();
        Cate cate = new Cate();
        cate.eat();
        Frog frog = new Frog();
        frog.swimming();
    }

    private static void sporterTest(){
        PingPangSporter sporter = new PingPangSporter("刘国梁",22,1);
        sporter.speakingEnglish();
        sporter.study();
        sporter.speakingSpanish();
        // 接口中的静态方法调用
        English.spaekingChinesse();
    }

    private static void coachTest(){
        BasketballCoach coach = new BasketballCoach("乔丹",55,1);
        coach.teach();
    }
}