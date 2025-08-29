import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LotterySimulator {
    private static final int TOTAL_BALLS = 100;
    private static final int DRAW_COUNT = 10;

    public static void main(String[] args) {
        ArrayList<Integer> balls = new ArrayList<>();

        for (int i = 0; i < TOTAL_BALLS; i++) {
            balls.add(i + 1);
        }

        List<Integer> result = drawLottery(balls);

        System.out.println(result);
    }

    public static List<Integer> drawLottery(List<Integer> numbers) {
        Collections.shuffle(numbers);
        return numbers.subList(0, DRAW_COUNT);
    }
}
