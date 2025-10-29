import java.util.Scanner;

public class DN01_63250084 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int height = scanner.nextInt();
        int width = scanner.nextInt();

        int minSize = height < width ? height : width;

        int numSquares = 0;

        for (int i = 1; i <= minSize; i++) {
            numSquares += (height - i) * (width - i);
        }

        System.out.println(numSquares);
    }
}
