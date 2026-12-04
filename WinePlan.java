/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.task7;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author admin
 */
public class WinePlan {

    static final int BARRELS = 1000;
    int testers;
    int barrels;
    boolean possible;
    List<List<Integer>> schedule = new ArrayList<>();   

    
    static WinePlan designWineTests(int testers) {
        return new WinePlan(testers, BARRELS);
    }

    WinePlan(int testers, int barrels) {
        this.testers = testers;
        this.barrels = barrels;

        // How many barrels can these testers handle
        long capacity = 1;
        for (int i = 0; i < testers && capacity < barrels; i++) {
            capacity = capacity * 2;
        }
        possible = capacity >= barrels;

        for (int t = 0; t < testers; t++) {
            schedule.add(new ArrayList<>());
        }
        if (possible) {
            divide(0, barrels - 1, testers - 1);
        }
    }

   
    void divide(int lo, int hi, int t) {
        if (lo == hi) return;                   
        int mid = (lo + hi) / 2;                
        for (int b = mid + 1; b <= hi; b++) {
            schedule.get(t).add(b);              // tester t drinks the right half
        }
        divide(lo, mid, t - 1);                  
        divide(mid + 1, hi, t - 1);            
    }

    // dead[t] is true if tester t died.
    int decode(boolean[] dead) {
        return find(0, barrels - 1, testers - 1, dead);
    }

    int find(int lo, int hi, int t, boolean[] dead) {
        if (lo == hi) return lo;                 // one barrel left = the poisoned one
        int mid = (lo + hi) / 2;
        if (dead[t]) {
            return find(mid + 1, hi, t - 1, dead);   // tester died poison in right half
        } else {
            return find(lo, mid, t - 1, dead);       // tester lived posion in left half
        }
    }
}

