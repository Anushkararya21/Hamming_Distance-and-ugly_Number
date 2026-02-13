import java.util.Scanner;

public class HammingDistance {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt();
        int y = sc.nextInt();

        int count = 0;

        for (int i = 0; i < 32; i++) {

            if ((x & 1) != (y & 1)) {
                count++;
            }

            x = x >>> 1;
            y = y >>> 1;
        }

        System.out.println(count);
    }
}
