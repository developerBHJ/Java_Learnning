package PokeGame;

import java.util.Random;

public class CodeUtil {

    public static String getCode(int count){
        String letters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
        Random random = new Random();
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < count; i ++){
            result.append(letters.charAt(random.nextInt(letters.length())));
        }
        return result.toString();
    }
}
