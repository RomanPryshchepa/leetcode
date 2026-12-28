package com.leetcode.lc933;

import java.util.Deque;
import java.util.LinkedList;

/**
 * Your RecentCounter object will be instantiated and called as such:
 * RecentCounter obj = new RecentCounter();
 * int param_1 = obj.ping(t);
 */
class RecentCounter {
    private final Deque<Integer> time;


    public RecentCounter() {
        time = new LinkedList<>();
    }

    public int ping(int t) {
        time.addLast(t);
        while (!time.isEmpty() && time.getLast() - time.getFirst() > 3000)
            time.removeFirst();
        return time.size();
    }
}