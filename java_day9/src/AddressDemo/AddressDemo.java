package AddressDemo;

import java.util.ArrayList;
import java.util.HashMap;

/*
需求：
定义一个Map集合，键为 province 值表示 city，市有多个
添加完毕，遍历输出格式如下：
江苏省=南京市，扬州市，苏州市，无锡市，常州市
 */
public class AddressDemo {

    public static void main(String[] args) {

test();
    }

    private static void test(){
        HashMap<String, ArrayList<String>> arrayListHashMap = new HashMap<>();
        ArrayList<String> cities = new ArrayList<>();
        cities.add("苏州市");
        cities.add("南京市");
        cities.add("无锡市");
        arrayListHashMap.put("江苏省",cities);
        ArrayList<String> cities1 = new ArrayList<>();
        cities1.add("西安市");
        cities1.add("临潼市");
        cities1.add("汉中市");
        arrayListHashMap.put("陕西省",cities1);
        arrayListHashMap.forEach((key,value)-> System.out.println(key + "=" + String.join(",",value)));
    }
}
