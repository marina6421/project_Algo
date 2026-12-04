/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.task7;
 import java.util.List;
/**
 *
 * @author admin
 */

public class Task7 {

    static boolean[] whoDies(WinePlan plan, int poisoned) {
        boolean[] dead = new boolean[plan.testers];
        for (int t = 0; t < plan.testers; t++) {
            dead[t] = plan.schedule.get(t).contains(poisoned);
        }
        return dead;
    }

    public static void main(String[] args) {
        int[] testerCounts = {10, 8, 9};

        for (int testers : testerCounts) {
            WinePlan plan = WinePlan.designWineTests(testers);
            System.out.println( testers + " testers, " + WinePlan.BARRELS + " barrels");
            System.out.println("Possible: " + plan.possible);

            if (!plan.possible) {
                System.out.println("Only " + (1 << testers) + " possible outcomes, fewer than "
                        + WinePlan.BARRELS + " barrels\n");
                continue;
            }
            System.out.println("Everyone drinks on day 0, results on day 30, feast on day 35");

            for (int t = 0; t < testers; t++) {
                List<Integer> barrels = plan.schedule.get(t);
                int size = barrels.size();
                System.out.println("Tester " + t + " drinks " + size + " barrels, e.g. "
                        + barrels.subList(0, Math.min(5, size)));
            }

            //one poisoned barrel
            int poisoned = 737;
            boolean[] dead = whoDies(plan, poisoned);
            String deadList = "";
            for (int t = 0; t < testers; t++) {
                if (dead[t]) deadList += t + " ";
            }
            System.out.println("Poisoned barrel: " + poisoned);
            System.out.println("Dead testers after 30 days: " + deadList.trim());
            System.out.println("Our function says barrel: " + plan.decode(dead));

            //every possible poisoned barrel
            int correct = 0;
            for (int p = 0; p < WinePlan.BARRELS; p++) {
                if (plan.decode(whoDies(plan, p)) == p) correct++;
            }
            System.out.println("All cases correct: " + correct + " / " + WinePlan.BARRELS + "\n");
        }
    }
}

