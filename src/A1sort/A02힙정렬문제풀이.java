package A1sort;

import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;

public class A02힙정렬문제풀이 {
    public static void main(String[] args) {
//        명예의 전당 : 프로그래스
//        야근지수 : 프로그래머스
        int n = 4;
        int[] works = {4,3,3};

        Queue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());
        for (int i = 0; i < works.length; i++) {
        pq.add(works[i]);
        }
        for (int i = 0; i < n; i++) {
            
        }

    }
}
