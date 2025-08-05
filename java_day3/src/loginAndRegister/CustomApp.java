package loginAndRegister;
import java.util.Scanner;

public class CustomApp {
    private String choose;

    public void initSystem() {
        System.out.println("------------- 欢迎来到黑马学生管理系统 -------------");
        loop:
        while (true) {
            System.out.println("1:注册 2:登录 3:退出  请选择您需要的操作：");
            Scanner scanner = new Scanner(System.in);
            choose = scanner.next();
            switch (choose){
                case "1" -> register();
                case "2" -> login();
                case "3" -> {
                    System.out.println("退出");
                    break loop;
                }
                default -> {
                    System.out.println("没有该选项");
                }
            }
        }
    }

    private void register(){
        System.out.println("注册");
    }

    private void login(){
        System.out.println("登录");
    }
}
