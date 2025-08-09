import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MatterManager manager = new MatterManager();

        while (true) {
            System.out.println("\n1. Add Matter\n2. Delete Matter\n3. Change State\n4. View Matters\n5. Summary\n6. Exit");
            System.out.print("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter name: ");
                    manager.addMatter(sc.nextLine());
                }
                case 2 -> {
                    System.out.print("Enter name: ");
                    manager.deleteMatter(sc.nextLine());
                }
                case 3 -> {
                    System.out.print("Enter name: ");
                    if (!manager.changeState(sc.nextLine()))
                        System.out.println("State change not allowed.");
                }
                case 4 -> manager.showMatters();
                case 5 -> manager.summary();
                case 6 -> {
                    System.out.println("Exiting.");
                    return;
                }
                default -> System.out.println("Invalid option.");
            }
        }
    }
}
