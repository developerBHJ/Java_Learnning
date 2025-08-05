import Generic.*;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        ArrayList<Cat> catList = new ArrayList<>();
        catList.add(new PersianCat("罗小黑",1));
        catList.add(new LihuaCate("星辰",2));
        keepCatPet(catList);

        ArrayList<Dog> dogList = new ArrayList<>();
        dogList.add(new HuskyDog("哈士奇",3));
        dogList.add(new TaiDiDog("温蒂",1));
        keepDogPet(dogList);
    }

    private static void keepCatPet(ArrayList<? extends Cat> list){
        list.forEach(item -> item.eat());
    }

    private static void keepDogPet(ArrayList<? extends Dog> list){
        list.forEach(item -> item.eat());
    }
}