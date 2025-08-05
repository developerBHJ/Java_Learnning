import java.util.Scanner;

public class TiketTest {
    /*
    机票价格按照淡季、旺季；头等舱、经济舱收费
    输入机票原价、月份、舱位，按照如下规则计算机票价格：
    旺季（5-10月）头等舱9折，经济舱8.5折
    淡季（11月到来年4月）头等舱7折，经济舱6.5折
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入机票的原价：");
        int price = scanner.nextInt();
        System.out.println("请输入想购买的舱位 0为经济舱 1为头等舱：");
        int seat = scanner.nextInt();
        System.out.println("请输入当前月份：");
        int month = scanner.nextInt();
        int result = calculatePrice(price,seat,month);
        System.out.println("打折之后的机票价格是：" + result);
    }

    /*
    根据原价，季节，舱位计算价格
    originPrice：原价
    seat：舱位 0:经济舱，1:头等舱
    month：月份
    */
    public static int calculatePrice(int originPrice,int seat,int month){
        int result = originPrice;
        double dicount = 1.0;
        if (seat == 1){
            if (month >= 5 && month <= 10){
                dicount = 0.9;
            }else {
                dicount = 0.7;
            }
        }else{
            if (month >= 5 && month <= 10){
                dicount = 0.85;
            }else {
                dicount = 0.65;
            }
        }
        result = (int) (originPrice * dicount);
        return result;
    }
}
