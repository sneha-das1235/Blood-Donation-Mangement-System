
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Donor> donors = new ArrayList<>();
        ArrayList<Recipient> recipients = new ArrayList<>();
        ArrayList<BloodRequest> requests = new ArrayList<>();

        int nextDonorId = 1;
        int nextRecipientId = 1;
        int nextRequestId = 1;

        while (true) {
            System.out.println("\n===== BLOOD DONATION MANAGEMENT SYSTEM =====");
            System.out.println("1. Register Donor");
            System.out.println("2. View All Donors");
            System.out.println("3. Search Donor by Blood Group");
            System.out.println("4. Update Donor");
            System.out.println("5. Delete Donor");
            System.out.println("6. Register Recipient");
            System.out.println("7. View All Recipients");
            System.out.println("8. Register Blood Request");
            System.out.println("9. View All Blood Requests");
            System.out.println("10. Exit");

            System.out.print("Enter your choice: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter Blood Group: ");
                    String bloodGroup = sc.nextLine();

                    donors.add(new Donor(nextDonorId, name, age,bloodGroup));

                    System.out.println("Donor registered successfully!");
                    System.out.println("Donor ID: " + nextDonorId);
                    nextDonorId++;
                    break;

                case 2:
                    if (donors.isEmpty()) {
                        System.out.println("No donors found.");
                    } else {
                        for (Donor d : donors) {
                            d.displayDetails();
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Blood Group to Search: ");
                    String searchGroup = sc.nextLine();
                    boolean found = false;
                    for (Donor d : donors){
                        if (d.getBloodGroup().equalsIgnoreCase(searchGroup)) {
                            d.displayDetails();
                            found = true;
                        }
                    }if(!found){
                        System.out.println("No matching donor found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter Donor ID to Update: ");
                    int updateId = Integer.parseInt(sc.nextLine());
                    boolean updated = false;
                    for(Donor d : donors){
                        if (d.getDonorId() == updateId) {

                            System.out.print("Enter New Name: ");
                            d.setName(sc.nextLine());

                            System.out.print("Enter New Age: ");
                            d.setAge(Integer.parseInt(sc.nextLine()));

                            System.out.print("Enter New Blood Group: ");
                            d.setBloodGroup(sc.nextLine());

                            System.out.println("Donor updated successfully!");
                            updated = true;
                            break;
                        }
                    }
                    if (!updated) {
                        System.out.println("Donor ID not found.");
                    }
                    break;

                case 5:
                    System.out.print("Enter Donor ID to Delete: ");
                    int deleteId = Integer.parseInt(sc.nextLine());
                    boolean deleted = false;
                    for (int i = 0; i < donors.size(); i++) {
                        if (donors.get(i).getDonorId() == deleteId) {
                            donors.remove(i);
                            deleted = true;
                            System.out.println("Donor deleted successfully!");
                            break;
                        }
                    }
                    if (!deleted) {
                        System.out.println("Donor ID not found.");
                    }
                    break;

                case 6:
                    System.out.print("Enter Recipient Name: ");
                    String rName = sc.nextLine();
                    System.out.print("Enter Age: ");
                    int rAge = Integer.parseInt(sc.nextLine());
                    System.out.print("Enter Required Blood Group: ");
                    String rBlood = sc.nextLine();

                    recipients.add(new Recipient(nextRecipientId, rName,rAge, rBlood));

                    System.out.println("Recipient registered successfully!");
                    System.out.println("Recipient ID: " + nextRecipientId);
                    nextRecipientId++;
                    break;

                case 7:
                    if (recipients.isEmpty()) {
                        System.out.println("No recipients found.");
                    } else {
                        for (Recipient r : recipients) {
                            r.displayDetails();
                        }
                    }
                    break;

                case 8:
                    System.out.print("Enter Recipient Name: ");
                    String reqName = sc.nextLine();

                    System.out.print("Enter Required Blood Group: ");
                    String reqBlood = sc.nextLine();

                    System.out.print("Enter Hospital Name: ");
                    String hospital = sc.nextLine();

                    requests.add(new BloodRequest(nextRequestId, reqName,reqBlood, hospital));

                    System.out.println("Blood request registered successfully!");
                    System.out.println("Request ID: " + nextRequestId);
                    nextRequestId++;
                    break;

                case 9:
                    if (requests.isEmpty()) {
                        System.out.println("No blood requests found.");
                    } else {
                        for (BloodRequest request : requests) {
                            request.displayRequest();
                        }
                    }
                    break;

                case 10:
                    System.out.println("Thank you for using the system!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
