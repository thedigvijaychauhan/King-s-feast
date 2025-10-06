import java.util.*;

public class KingsFeast {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();
        int maxFood = arr[0];
        for (int i = 1; i < n; i++) if (arr[i] > maxFood) maxFood = arr[i];
        System.out.println(maxFood);
    }
}
