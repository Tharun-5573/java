import java.util.Scanner;

class SmartElectricityBillGenerator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter units consumed: ");
        int units = sc.nextInt();

        System.out.print("Enter age: ");
        int age = sc.nextInt();

        if (units <= 0) {
            System.out.println("Invalid Units");
            return;
        }

        boolean isSenior = age >= 60;

        double bill = calculateBill(units);
        double finalBill = applyDiscounts(bill, isSenior);

        printCategory(units);

        System.out.println("Units consumed: " + units);
        System.out.printf("Final Bill: ₹%.2f\n", finalBill);
    }

    static double calculateBill(int units) {
        if (units <= 100)
            return units * 5;
        else if (units <= 300)
            return 100 * 5 + (units - 100) * 7;
        else
            return 100 * 5 + 200 * 7 + (units - 300) * 10;
    }

    static double applyDiscounts(double bill, boolean isSenior) {
        if (bill > 2000)
            bill *= 0.90;

        if (isSenior)
            bill *= 0.95;

        return bill;
    }

    static void printCategory(int units) {

        int category = (units <= 100) ? 1 : (units <= 300) ? 2 : 3;

        switch (category) {
            case 1:
                System.out.println("Low Usage");
                break;
            case 2:
                System.out.println("Moderate Usage");
                break;
            case 3:
                System.out.println("High Usage");
                break;
            default:
                System.out.println("Invalid category");
        }
    }
}