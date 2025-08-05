import RegexDemo.RegexDemo;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

       boolean result = MathDemo.primeNumber(91);
//       System.out.println(result);

//       MathDemo.isSelfPower();
//       MathDemo.isSelfPower1();
//       MathDemo.isSelfPower2();

//       regexTest1();
       regexTest2();
    }


    private static void regexTest(){
        RegexDemo demo = new RegexDemo();
        boolean result = demo.checkQQ("992982882");
        System.out.println(result);
        boolean result1 = demo.checkQQ("0992982882");
        System.out.println(result1);
        boolean result2 = demo.checkQQ("99298");
        System.out.println(result2);
        boolean result3 = demo.checkQQ("99298828822ss");
        System.out.println(result3);


        boolean result4 = demo.checkQQ1("992982882");
        System.out.println(result4);
        boolean result5 = demo.checkQQ1("0992982882");
        System.out.println(result5);
        boolean result6 = demo.checkQQ1("99298");
        System.out.println(result6);
        boolean result7 = demo.checkQQ1("99298828822ss");
        System.out.println(result7);
    }

    private static void regexTest1(){
        RegexDemo demo = new RegexDemo();
        boolean result = demo.checkPhoneNumber("18161762636");
        System.out.println(result);
        boolean result1 = demo.checkPhoneNumber("28161762636");
        System.out.println(result1);
        boolean result2 = demo.checkPhoneNumber("1816176263");
        System.out.println(result2);

        boolean result3 = demo.checkPhoneNumber("029-912811");
        System.out.println(result3);
    }

    private static void regexTest2(){
        RegexDemo demo = new RegexDemo();
        boolean result = demo.checkEmail("330792714@qq.com");
        System.out.println(result);
        boolean result1 = demo.checkEmail("zhang_qi@itecast.cnn");
        System.out.println(result1);
        boolean result2 = demo.checkEmail("hegu_bai@163.com");
        System.out.println(result2);
        boolean result3 = demo.checkEmail("huge_bai@capgmini.com.cn");
        System.out.println(result3);
    }

}