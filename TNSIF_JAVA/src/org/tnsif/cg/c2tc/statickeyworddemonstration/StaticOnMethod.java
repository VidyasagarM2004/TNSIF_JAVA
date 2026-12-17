package org.tnsif.cg.c2tc.statickeyworddemonstration;

class BillUtil {

    static double calculateGST(double amount, double gstPercent) {
        return amount * gstPercent / 100;
    }

    static double calculateTotal(double amount, double gstPercent) {
        return amount + calculateGST(amount, gstPercent);
    }
}

public class StaticOnMethod {

    public static void main(String[] args) {
        System.out.println("Item1 GST   : " + BillUtil.calculateGST(1000, 18));
        System.out.println("Item1 Total : " + BillUtil.calculateTotal(1000, 18));

        System.out.println("Item2 GST   : " + BillUtil.calculateGST(500, 5));
        System.out.println("Item2 Total : " + BillUtil.calculateTotal(500, 5));
    }
}