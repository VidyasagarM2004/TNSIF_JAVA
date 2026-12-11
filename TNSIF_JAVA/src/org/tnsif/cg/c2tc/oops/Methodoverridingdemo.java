package org.tnsif.cg.c2tc.oops;

class Bank {

}

class Sbi extends Bank {

    void getLoanInterestRate() {
        System.out.println("Sbi interest rate: 7%");
    }

}

public class Methodoverridingdemo {

    public static void main(String args[]) {

        Sbi s = new Sbi();
        s.getLoanInterestRate();

    }

}