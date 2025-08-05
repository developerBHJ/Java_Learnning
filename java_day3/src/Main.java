import loginAndRegister.CustomApp;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
/*
学生管理系统
 */
public class Main {
    public static void main(String[] args) {
        initLoginSystem();
    }

    private static void initLoginSystem(){
        CustomApp app = new CustomApp();
        app.initSystem();
    }

    private static void initStudentSystem(){
        StudentSystem system = new StudentSystem();
        system.initSystem();
    }
}