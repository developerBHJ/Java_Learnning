import java.util.Arrays;
import java.util.Scanner;

public class ScoringDemo {

    public static void main(String[] args) {
        double result = judgesScore();
        System.out.println("选手最终得分是：" + result);
    }

    /*
    有6个评委给选手打分，按规则计算选手的最终得分
    规则：
    去掉最高分、去掉最低分
    计算剩余4个评委的平均分
     */
    private static int judgesScore() {
        int[] scores = getScores(6);
        int max = getMaxScore(scores);
        int min = getMinScore(scores);
        System.out.println(Arrays.toString(scores));
        System.out.println("选手最高得分：" + max);
        System.out.println("选手最低得分" + min);
        return (getSum(scores) - max - min) / (scores.length - 2);
    }

    /*
    多个评委给选手打分
    返回选手的分数数组
     */
    private static int[] getScores(int count) {
        int[] scores = new int[count];
        Scanner scanner = new Scanner(System.in);
        for (int i = 0; i < scores.length; i++) {
            System.out.println("请开始给选手打分：");
            scores[i] = scanner.nextInt();
        }
        return scores;
    }

    /*
    获取最大分数
     */
    private static int getMaxScore(int[] scores) {
        int max = scores[0];
        for (int temp : scores) {
            if (temp > max) {
                max = temp;
            }
        }
        return max;
    }

    /*
     获取最小分数
    */
    private static int getMinScore(int[] scores) {
        int min = scores[0];
        for (int temp : scores) {
            if (temp < min) {
                min = temp;
            }
        }
        return min;
    }
    /*
    数组求和
     */
    private static int getSum(int[] scores){
        int result = 0;
        for (int score : scores) {
            result += score;
        }
        return result;
    }
}
