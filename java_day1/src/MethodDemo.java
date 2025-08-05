public class MethodDemo {

    public static void main(String[] args) {
        getSum(10,20);
        int result = getSum1(99,2555);
        System.out.print("\n99+2555的结果是:" + result);
    }

    public static void getSum(int num1,int num2){
        int result = num1 + num2;
        System.out.print("两个数的和" + result);
    }

    public static int getSum1(int num1,int num2){
        return num1 + num2;
    }
}
