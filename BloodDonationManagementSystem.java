import java.util.*;
import java.time.*;
import java.time.format.DateTimeParseException;
// Abstract Parent Class
abstract class Person {
    private String name;
    private int age;
    private String contact;
    public Person(String name, int age, String contact) {
        this.name = name;
        this.age = age;
        this.contact = contact;
    }
    public String getName() {
        return name;
    }
    public int getAge() {
        return age;
    }
    public String getContact() {
        return contact;
    }
    abstract void displayDetails();
}
// Donor Class
class Donor extends Person {
    private String bloodGroup;
    private LocalDate lastDonationDate;
    public Donor(String name, int age, String contact,String bloodGroup, LocalDate lastDonationDate) {
        super(name, age, contact);
        this.bloodGroup = bloodGroup;
        this.lastDonationDate = lastDonationDate;
    }
    public String getBloodGroup() {
        return bloodGroup;
    }
    public LocalDate getLastDonationDate() {
        return lastDonationDate;
    }
    // Check 3 months eligibility
    public boolean isEligible() {
        if (lastDonationDate == null) {
            return true;
        }
        LocalDate eligibleDate = LocalDate.now().minusMonths(3);
        return !lastDonationDate.isAfter(eligibleDate);
    }
    @Override
    void displayDetails() {
        System.out.println("Name: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Contact: " + getContact());
        System.out.println("Blood Group: " + bloodGroup);
        System.out.println("Last Donation: " +(lastDonationDate == null ? "Never" : lastDonationDate));
    }
}
// Recipient Class
class Recipient extends Person {
    private String requiredBloodGroup;
    public Recipient(String name, int age, String contact,String requiredBloodGroup) {
        super(name, age, contact);
        this.requiredBloodGroup = requiredBloodGroup;
    }
    public String getRequiredBloodGroup() {
        return requiredBloodGroup;
    }
    @Override
    void displayDetails() {
        System.out.println("Name: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Contact: " + getContact());
        System.out.println("Required Blood Group: " + requiredBloodGroup);
    }
}
// Blood Request Class
class BloodRequest {
    private Recipient recipient;
    private String status;
    public BloodRequest(Recipient recipient) {
        this.recipient = recipient;
        this.status = "Pending";
    }
    public Recipient getRecipient() {
        return recipient;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
}
// Main Management System
public class BloodDonationManagementSystem {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Donor> donors = new ArrayList<>();
    static ArrayList<BloodRequest> requests = new ArrayList<>();
    // Register Donor
    static void registerDonor() {
        System.out.println("\n----- DONOR REGISTRATION -----");
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Age: ");
        int age = Integer.parseInt(sc.nextLine());
        System.out.print("Enter Contact Number: ");
        String contact = sc.nextLine();
        System.out.print("Enter Blood Group: ");
        String bloodGroup = sc.nextLine().toUpperCase();
        System.out.print("Last Donation Date (YYYY-MM-DD),");
        System.out.print(" or type NEVER: ");
        String dateInput = sc.nextLine();
        LocalDate lastDonationDate = null;
        if (!dateInput.equalsIgnoreCase("NEVER")) {
            lastDonationDate = LocalDate.parse(dateInput);
            if (lastDonationDate.isAfter(LocalDate.now())) {
                System.out.println("Invalid future donation date!");
                return;
            }
        }
        Donor donor = new Donor(name, age, contact,bloodGroup, lastDonationDate);
        donors.add(donor);
        System.out.println("\nDonor Registered Successfully!");
    }
    // Display All Donors
    static void displayDonors() {
        System.out.println("\n----- REGISTERED DONORS -----");
        if (donors.isEmpty()) {
            System.out.println("No Donors Registered!");
            return;
        }
        for (Donor d : donors) {
            d.displayDetails();
            System.out.println("----------------------");
        }
    }
    // Register Blood Request
    static void requestBlood() {
        System.out.println("\n----- BLOOD REQUEST -----");
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Age: ");
        int age = Integer.parseInt(sc.nextLine());
        System.out.print("Enter Contact Number: ");
        String contact = sc.nextLine();
        System.out.print("Enter Required Blood Group: ");
        String bloodGroup = sc.nextLine().toUpperCase();
        Recipient recipient = new Recipient(name, age, contact,bloodGroup);
        BloodRequest request = new BloodRequest(recipient);
        requests.add(request);
        System.out.println("\nBlood Request Registered!");
        findDonor(request);
    }
    // Find matching donor
    static void findDonor(BloodRequest request) {
        Recipient recipient = request.getRecipient();
        ArrayList<Donor> matchingDonors = new ArrayList<>();
        // Filter donors by blood group and eligibility
        for (Donor d : donors) {
            if (d.getBloodGroup().equalsIgnoreCase(recipient.getRequiredBloodGroup())&& d.isEligible()) {
                matchingDonors.add(d);
            }
        }
        if (matchingDonors.isEmpty()) {
            request.setStatus("No Eligible Donor Found");
            System.out.println("Sorry! No eligible matching donor found.");
            return;
        }

        System.out.println("\nEligible Donors Found: "+ matchingDonors.size());
        // Send request one by one
        for (Donor d : matchingDonors) {
            System.out.println("\n--------------------------");
            System.out.println("Donation Request");
            System.out.println("--------------------------");
            System.out.println("Donor Name: " + d.getName());
            System.out.println("Blood Group: " + d.getBloodGroup());
            System.out.println("\n1. Accept Request");
            System.out.println("2. Reject Request");
            System.out.print("Enter Choice: ");
            String choice = sc.nextLine();
            if (choice.equals("1")) {
                request.setStatus("Accepted");
                System.out.println("\nRequest Accepted!");
                System.out.println("\n----- CONTACT DETAILS -----");
                System.out.println("Donor Name: " + d.getName());
                System.out.println("Donor Contact: " + d.getContact());
                System.out.println("\nRecipient Name: "+ recipient.getName());
                System.out.println("Recipient Contact: "+ recipient.getContact());
                System.out.println("\nBoth parties can now coordinate.");
                return;
            } else if (choice.equals("2")) {
                System.out.println("Donor Rejected the Request.");
                System.out.println("Searching for Next Nearest Donor...");
            } else {
                System.out.println("Invalid Choice. Moving to next donor.");
            }
        }
        request.setStatus("No Donor Accepted");
        System.out.println("\nSorry! No donor accepted the request.");
    }
    // Display Blood Requests
    static void displayRequests() {
        System.out.println("\n----- BLOOD REQUEST HISTORY -----");
        if (requests.isEmpty()) {
            System.out.println("No Blood Requests Found!");
            return;
        }
        for (BloodRequest r : requests) {
            Recipient recipient = r.getRecipient();
            System.out.println("Recipient: " + recipient.getName());
            System.out.println("Blood Group: " + recipient.getRequiredBloodGroup());
            System.out.println("Status: " + r.getStatus());
            System.out.println("----------------------");
        }
    }
    // Main Method
    public static void main(String[] args) {
        while (true) {
            System.out.println("\n================================");
            System.out.println(" BLOOD DONATION MANAGEMENT SYSTEM");
            System.out.println("================================");
            System.out.println("1. Register Donor");
            System.out.println("2. Display All Donors");
            System.out.println("3. Request Blood");
            System.out.println("4. Display Blood Requests");
            System.out.println("5. Exit");
            System.out.print("\nEnter Your Choice: ");
            String choice = sc.nextLine();
            try {
                switch (choice) {
                    case "1":
                        registerDonor();
                        break;
                    case "2":
                        displayDonors();
                        break;
                    case "3":
                        requestBlood();
                        break;
                    case "4":
                        displayRequests();
                        break;
                    case "5":
                        System.out.println("Thank You for Using Our System!");
                        return;
                    default:
                        System.out.println("Invalid Choice!");
                }
            } catch (DateTimeParseException e) {
                System.out.println("Invalid Date! Use YYYY-MM-DD format.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid Number Input!");
            } catch (Exception e) {
                System.out.println("Something Went Wrong: " + e.getMessage());
            }
        }
    }
}