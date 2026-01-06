import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        ArrayList<Staff> staffList = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=== grocery store staff management system ===");
            System.out.println("1. add cashier");
            System.out.println("2. add manager");
            System.out.println("3. show all staff");
            System.out.println("4. demonstrate POLYMORPHISM");
            System.out.println("5. EXIT=>");
            System.out.print("CHOOSE with numbers: ");

            choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("ID: ");
                    int cId = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("NAME: ");
                    String cName = scanner.nextLine();

                    System.out.print("SALARY: ");
                    double cSalary = scanner.nextDouble();

                    System.out.print("Reg №: ");
                    int regNum = scanner.nextInt();

                    staffList.add(new Cashier(cId, cName, cSalary, regNum));
                    break;

                case 2:
                    System.out.print("ID: ");
                    int mId = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("NAME: ");
                    String mName = scanner.nextLine();

                    System.out.print("SALARY: ");
                    double mSalary = scanner.nextDouble();

                    System.out.print("TEAM_SIZE: ");
                    int teamSize = scanner.nextInt();

                    staffList.add(new Manager(mId, mName, mSalary, teamSize));
                    break;

                case 3:
                    for (Staff staff : staffList) {
                        System.out.println(staff);
                    }
                    break;

                case 4:
                    for (Staff staff : staffList) {
                        staff.work();
                        if (staff instanceof Manager) {
                            Manager m = (Manager) staff;
                            System.out.println("Manager team size: " + m.getTeamSize());
                        }
                    }
                    break;

                case 5:
                    System.out.println("Exiting____________");
                    break;

                default:
                    System.out.println("Invalid optionus");
            }

        } while (choice != 5);

        scanner.close();
    }
}
