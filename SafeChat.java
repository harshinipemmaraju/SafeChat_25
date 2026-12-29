
import java.util.*;

public class SafeChat {

    // Repeated Message Detection using Hashing

    static void repeatedMessages(String[] hashes) {

        HashMap<String, Integer> map = new HashMap<>();

        int repeats = 0;
        String firstRepeat = "none";

        for (String hash : hashes) {

            int count = map.getOrDefault(hash, 0);

            if (count == 1 && firstRepeat.equals("none")) {
                firstRepeat = hash;
            }

            if (count > 0) {
                repeats++;
            }

            map.put(hash, count + 1);
        }

        System.out.println("Repeats = " + repeats);
        System.out.println("Distinct = " + map.size());
        System.out.println("First Repeat = " + firstRepeat);
    }


    // Disguised Word Detection using Dynamic Programming

    static int editDistance(String a, String b) {

        int n = a.length();
        int m = b.length();

        int[][] dp = new int[n + 1][m + 1];

        for (int i = 0; i <= n; i++) {
            dp[i][0] = i;
        }

        for (int j = 0; j <= m; j++) {
            dp[0][j] = j;
        }

        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= m; j++) {

                if (a.charAt(i - 1) == b.charAt(j - 1)) {

                    dp[i][j] = dp[i - 1][j - 1];

                } else {

                    dp[i][j] = 1 + Math.min(
                        dp[i - 1][j - 1],
                        Math.min(
                            dp[i - 1][j],
                            dp[i][j - 1]
                        )
                    );
                }
            }
        }

        return dp[n][m];
    }


    // Merging Moderator Flags using Two Pointers

    static int[] mergeFlags(int[] a, int[] b) {

        int n = a.length;
        int m = b.length;

        int[] result = new int[n + m];

        int i = 0;
        int j = 0;
        int k = 0;

        while (i < n && j < m) {

            if (a[i] <= b[j]) {
                result[k++] = a[i++];
            } else {
                result[k++] = b[j++];
            }
        }

        while (i < n) {
            result[k++] = a[i++];
        }

        while (j < m) {
            result[k++] = b[j++];
        }

        return result;
    }


    // Main Method

    public static void main(String[] args) {

        System.out.println("===== SAFECHAT =====\n");

        String[] hashes = {
            "h1", "h2", "h1", "h1", "h3", "h2"
        };

        repeatedMessages(hashes);


        System.out.println();

        String messageWord = "sp4mmer";
        String bannedWord = "spammer";

        System.out.println("Message Word = " + messageWord);
        System.out.println("Banned Word = " + bannedWord);
        System.out.println("Edit Distance = " +
                editDistance(messageWord, bannedWord));


        System.out.println();

        int[] moderatorA = {5, 12, 30};
        int[] moderatorB = {7, 12, 18, 40};

        System.out.println("Moderator A = " +
                Arrays.toString(moderatorA));

        System.out.println("Moderator B = " +
                Arrays.toString(moderatorB));

        System.out.println("Merged Flags = " +
                Arrays.toString(mergeFlags(moderatorA, moderatorB)));


        System.out.println("\n===== PROGRAM COMPLETED =====");
    }
}
