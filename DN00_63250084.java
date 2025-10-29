import java.util.Scanner;

public class DN00_63250084 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int numAll = scanner.nextInt();
        int numGive = scanner.nextInt();
        
        System.out.println(numAll/numGive);
        System.out.println(numAll%numGive);
    }
}