package org.tnsif.cg.c2tc.lambdaexp;
@FunctionalInterface
interface Salary1{
	double calculate(double salary, double bonusPercetage);
}

public class LambdaWithTwoPara {

	public static void main(String[] args) {
		Salary1 Totalsal=(salary,bonus)->salary+(salary*bonus/100);
		double result=Totalsal.calculate(40000,10);
		System.out.println("Total salary after bonus :"+result);

	}

}
