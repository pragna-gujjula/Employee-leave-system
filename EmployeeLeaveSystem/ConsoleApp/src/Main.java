import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        LeaveService service = new LeaveService();

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        System.out.print("Enter Password: ");
        String pass = sc.next();

        Employee emp = service.login(id, pass);

        if (emp == null) {
            System.out.println("Invalid Login! Try manager login with id 999 and password 'admin'");
            // manager simulated
            if(id==999 && pass.equals("admin")) {
                handleManager(sc, service);
            }
            return;
        }

        System.out.println("\nWelcome " + emp.name);

        while (true) {
            System.out.println("\n1. Apply Leave");
            System.out.println("2. View Leave History");
            System.out.println("3. Logout");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Leave Type (sick/casual/earned): ");
                    String type = sc.next();
                    service.applyLeave(emp.empId, type);
                    break;

                case 2:
                    service.viewHistory(emp.empId);
                    break;

                case 3:
                    System.out.println("Goodbye!");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    private static void handleManager(Scanner sc, LeaveService service) {
        while(true) {
            System.out.println("\nManager Menu:");
            System.out.println("1. List pending");
            System.out.println("2. Approve");
            System.out.println("3. Reject");
            System.out.println("4. Exit");
            int c = sc.nextInt();
            if(c==1) service.listPending();
            else if(c==2) {
                System.out.print("Enter leave_id to approve: "); int id=sc.nextInt();
                service.updateStatus(id, "APPROVED");
            } else if(c==3) {
                System.out.print("Enter leave_id to reject: "); int id=sc.nextInt();
                service.updateStatus(id, "REJECTED");
            } else break;
        }
    }
}
