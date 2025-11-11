import java.util.*;

public class Main {

    /**
     * Rod Cutting Problem - Dynamic Programming çözümü
     * Amaç: Çubuğu parçalara ayırarak maksimum kazancı bulmak
     * Ek olarak: Hangi uzunluklarda kesilirse bu kazanç elde edilir onu da gösterir.
     */
    public static void rodCutting(int[] price, int n) {
        int[] dp = new int[n + 1];      // dp[i]: uzunluğu i olan çubuğun max kazancı
        int[] cuts = new int[n + 1];    // cuts[i]: max kazanç elde etmek için yapılan ilk kesim uzunluğu

        dp[0] = 0; // Temel durum: uzunluk 0 iken kazanç 0'dır


        for (int i = 1; i <= n; i++) {
            int maxVal = Integer.MIN_VALUE;

            for (int j = 1; j <= i; j++) {
                int currentVal = price[j - 1] + dp[i - j];
                if (currentVal > maxVal) {
                    maxVal = currentVal;
                    cuts[i] = j; // en iyi kesim uzunluğunu kaydet
                }
            }

            dp[i] = maxVal; // maksimum kazancı  yaz
        }


        System.out.println("==========================================");
        System.out.println("PROBLEMİ ÇÖZMEK İÇİN ÇUBUK UZUNLUĞU GİR");
        System.out.println("==========================================");
        System.out.println("Çubuk uzunluğu: " + n);
        System.out.println("Maksimum kazanç: " + dp[n]);
        System.out.println("------------------------------------------");
        System.out.print("En uygun  kesim uzunlukları: ");

        // Kesim noktalarını geri takip et
        int length = n;
        while (length > 0) {
            System.out.print(cuts[length] + " ");
            length -= cuts[length];
        }
        System.out.println();
        System.out.println("==========================================");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("PROBLEMİ ÇÖZMEK İÇİN ÇUBUK UZUNLUĞU GİR");
        System.out.print("Çubuğun uzunluğunu giriniz (n): ");
        int n = sc.nextInt();

        int[] price = new int[n];
        System.out.println("Her uzunluk için fiyatları giriniz:");
        for (int i = 0; i < n; i++) {
            System.out.print("Uzunluk " + (i + 1) + ": ");
            price[i] = sc.nextInt();
        }

        rodCutting(price, n);
    }
}