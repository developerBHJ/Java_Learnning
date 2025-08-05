import java.util.Random;

public class RandomVerificationCode {

    public static void main(String[] args) {
        String result = creatVerificationCode();
        System.out.println("生成的随机验证码是：" + result);
    }

    /*
    随机产生一个5位的验证码，
    验证码规则：
    长度为 5
    前四位为英文字母，不区分大小写
    最后一位是数字
     */
    private static String creatVerificationCode(){
        // 1、把大小写字母放进数组中
        char[] chars = new char[52];
        // ASCII码表
        for (int i = 0; i < chars.length; i ++) {
            if (i <= 25) {
                // 添加小写字母
                chars[i] = (char) (97 + i);
            } else {
                // 添加大写字母
                chars[i] = (char) (65 + i - 26);
            }
        }
        // 2、从数组里面随机抽取4次
        String result = "";
        Random r = new Random();
        for (int i = 0;i < 4;i ++){
            // 获取随机索引
            int randomIndex = r.nextInt(chars.length);
            // 根据随机索引在数组里面取值
            result = result + chars[randomIndex];
        }
//        System.out.println(result);
        // 3、随机抽取一个数字0～9
        int number = r.nextInt(10);
        result = result + number;
        return result;
    }
}
