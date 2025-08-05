package RegexDemo;


/*
正则表达式
 */
public class RegexDemo {

    public RegexDemo(){}

    /*
    校验QQ号：
    长度：6位～20位
    0不能在开头
    必须全部是数字
     */
    public boolean checkQQ(String str){
        int length = str.length();
        if (length < 6 || length > 20){
            return false;
        }
        if (str.startsWith("0")){
            return false;
        }
        for (int i = 0; i < length; i ++){
            char c = str.charAt(i);
            if (c < '0' || c > '9'){
                return false;
            }
        }
        return true;
    }

    public boolean checkQQ1(String str){
        String regex = "[1-9]\\d{5,19}";
        return str.matches(regex);
    }


    public boolean checkPhoneNumber(String phoneNumber){
        // 手机号码
        String regex = "1[3-9]\\d{9}";
        // 固定电话号码
        String regex1 = "0\\d{2,3}-?[1-9]\\d{4,9}";
        return phoneNumber.matches(regex) || phoneNumber.matches(regex1);
    }


    public boolean checkEmail(String email){
        String regex = "\\w+@[\\w&&[^_]]{2,6}(\\.[a-zA-z]{2,3}){1,2}";
        return email.matches(regex);
    }
}
