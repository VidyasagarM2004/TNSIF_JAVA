package org.tnsif.cg.c2tc.super_this_instanceofDemo;

class Patient1 {
    String patientId = "P201";
    String name = "Suresh";

    void showBill() {
        System.out.println("Patient Id: " + patientId);
        System.out.println("Patient Name: " + name);
    }
}

class InsurePatient1 extends Patient1 {
    String insuranceCompany = "Star Health";

    @Override
    void showBill() {
        super.showBill();                       // calls Patient1's showBill()
        System.out.println("Insurance company: " + insuranceCompany);
    }
}

public class SuperOnMethodDemo {
    public static void main(String[] args) {
        InsurePatient1 ip = new InsurePatient1();
        ip.showBill();
    }
}