import java.util.*;

public class BeautifulMatrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int moves = 0;
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                if (sc.nextInt() == 1) {
                    moves = Math.abs(i - 3) + Math.abs(j - 3);
                    break;
                }
            }
        }
        System.out.println(moves);
        sc.close();
    }
}
