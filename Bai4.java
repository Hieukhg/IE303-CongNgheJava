import java.util.*;

public class Bai4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap so luong phan tu: ");
        int n = sc.nextInt();
        
        System.out.print("Nhap tong muc tieu (k): ");
        int k = sc.nextInt();

        int[] a = new int[n];
        System.out.println("Nhap " + n + " phan tu cua mang:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        findLongestSubsequence(a, k);
        
        sc.close();
    }

    public static void findLongestSubsequence(int[] a, int k) {
        int n = a.length;
        
        int[] dp = new int[k + 1];
        Arrays.fill(dp, -1);
        dp[0] = 0; 

        boolean[][] chosen = new boolean[n][k + 1];

        for (int i = 0; i < n; i++) {
            for (int j = k; j >= a[i]; j--) {
                if (dp[j - a[i]] != -1) {
                    if (dp[j - a[i]] + 1 > dp[j]) {
                        dp[j] = dp[j - a[i]] + 1;
                        chosen[i][j] = true;
                    }
                }
            }
        }

        System.out.println("---------------------------");
        if (dp[k] == -1) {
            System.out.println("Khong tim thay day con nao co tong bang " + k);
        } else {
            List<Integer> result = new ArrayList<>();
            int currentSum = k;
            for (int i = n - 1; i >= 0; i--) {
                if (chosen[i][currentSum]) {
                    result.add(a[i]);
                    currentSum -= a[i];
                }
            }
            
            Collections.reverse(result);
            
            System.out.println("Ket qua day con dai nhat co tong bang: " + k);
            for (int num : result) {
                System.out.print(num + " ");
            }
            System.out.println("\nDo dai: " + dp[k]);
        }
    }
}