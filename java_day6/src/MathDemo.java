public class MathDemo {

    public MathDemo() {

    }

    /*
    判断一个数是否位质数
     */
    public static boolean primeNumber(int number) {
        int count = 0;
        for (int i = 2; i <= Math.sqrt(number); i++) {
            count++;
            if (number % 2 == 0) {
                return false;
            }
        }
        System.out.println("循环次数：" + count);
        return true;
    }

    /*
    判断一个数是不是 自幂数
    一个n位自然数等于自身各个数位上数字的n次幂之和
    例子：
    1^3 + 5^3 + 3^3 = 153
    1^4 + 6^4 + 3^4 + 4^4 = 1634
    如果自幂数是一位数也叫 独身数
    三位自幂数：水仙花数     四位自幂数：四夜玫瑰数
    七位自幂数：北斗七星数   八位自幂数：八仙数
    九位自幂数：九九重阳数   十位自幂数：十全十美数

    要求：
    1、统一有多少个水仙花数
    2、统计有多少个四叶玫瑰数，多少个五角星数
     */
    public static void isSelfPower() {
        int count = 0;
        for (int i = 100; i <= 999; i ++){
            int ge = i % 10;
            int shi = i / 10 % 10;
            int bai = i / 100 % 10;
            double sum = Math.pow(ge,3) + Math.pow(shi,3) + Math.pow(bai,3);
            if (sum == i){
                count ++;
                System.out.println(i);
            }
        }
        System.out.println("水仙花数个数为：" + count);
    }

    public static void isSelfPower1() {
        int count = 0;
        for (int i = 10; i <= 99; i ++){
            int ge = i % 10;
            int shi = i / 10 % 10;
            double sum = Math.pow(ge,2) + Math.pow(shi,2);
            if (sum == i){
                count ++;
                System.out.println(i);
            }
        }
        System.out.println("二位质数的个数为：" + count);
    }

    public static void isSelfPower2() {
        int count = 0;
        for (int i = 1000; i <= 9999; i ++){
            int ge = i % 10;
            int shi = i / 10 % 10;
            int bai = i / 100 % 10;
            int qian = i / 1000 % 10;
            double sum = Math.pow(ge,4) + Math.pow(shi,4) + Math.pow(bai,4) + Math.pow(qian,4);
            if (sum == i){
                count ++;
                System.out.println(i);
            }
        }
        System.out.println("四叶玫瑰数个数为：" + count);
    }
}
