package com.leetcode.lc1357;

import java.util.HashMap;
import java.util.Map;

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */
class Cashier {
    private final Map<Integer, Integer> productPrice;
    private int customerNumber;
    private final int discount;
    private final int n;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        productPrice = new HashMap<>();
        for (var i = 0; i < products.length; i++)
            productPrice.put(products[i], prices[i]);
        customerNumber = 0;
        this.discount = discount;
        this.n = n;
    }

    public double getBill(int[] product, int[] amount) {
        customerNumber++;
        var bill = 0.0;
        for (var i = 0; i < product.length; i++)
            bill += productPrice.get(product[i]) * amount[i];
        if (customerNumber % n == 0)
            bill *= ((100 - discount) / 100.0);
        return bill;
    }
}