package test;

import java.util.Random;

public class test4 {
    public static final int TOTAL_VOTERS = 1000;
    public static final int CANDIDATE_COUNT = 5;

    public static void main(String[] args) {
        Random r = new Random();
        int[] votes = new int[CANDIDATE_COUNT + 1];
        for (int i = 0; i < TOTAL_VOTERS; i++) {
            int ticket = r.nextInt(CANDIDATE_COUNT + 1);
            votes[ticket]++;
        }
        printResult(votes);
    }

    public static int findMaxVotes(int[] votes) {
        int maxVotes = votes[1];
        for (int i = 1; i < votes.length; i++) {
            if (votes[i] > maxVotes) {
                maxVotes = votes[i];
            }
        }
        return maxVotes;
    }

    public static void printResult(int[] votes) {
        for (int i = 1; i < votes.length; i++) {
            System.out.printf("第" + i + "个候选人得" + votes[i] + "票，得票率是：%.2f%%\n", votes[i] * 100 / (double) TOTAL_VOTERS);
        }
        int winner = findMaxVotes(votes);
        for (int i = 1; i < votes.length; i++) {
            if (votes[i] == winner) {
                System.out.printf("第" + i + "个候选人获票最多，得票数为" + votes[i] + "票\n");
            }
        }
        System.out.printf("弃票数为：" + votes[0] + "票\n");
        System.out.printf("弃票率是：%.2f%%\n", votes[0] * 100 / (double) TOTAL_VOTERS);
    }
}
