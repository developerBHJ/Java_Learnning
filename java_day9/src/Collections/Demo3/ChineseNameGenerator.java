package Collections.Demo3;
import java.util.ArrayList;
import java.util.Optional;
import java.util.Random;

public class ChineseNameGenerator {

    private static final String[] SURNAMES = {"王", "李", "张", "刘", "陈", "杨", "赵", "黄", "周", "吴"};
    private static final String[] GIVEN_NAMES = {"子轩", "雨桐", "浩然", "诗涵", "宇航", "若曦", "明哲", "雅雯", "嘉豪", "心怡", "天佑", "婉清", "俊杰", "晓萱", "静怡", "睿阳", "梦琪", "思远", "泽宇", "雨欣"};

    public static ArrayList<Student> generateStudent(int count, Optional<int[]> ages) {
        ArrayList<Student> students = new ArrayList<>();
        Random random = new Random();
        int[] defaultAge = {19,20,21,22};
        int[] ageRange = ages.orElse(defaultAge);
        for (int i = 0; i < count; i++) {
            String surname = SURNAMES[random.nextInt(SURNAMES.length)];
            String givenName = GIVEN_NAMES[random.nextInt(GIVEN_NAMES.length)];
            String name = surname + givenName;
            int ageIndex = random.nextInt(ageRange.length);
            int gender = random.nextInt(2) + 1;
            Student student = new Student(name,ageRange[ageIndex],gender);
            students.add(student);
        }
        return students;
    }
}
