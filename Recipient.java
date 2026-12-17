
public class Recipient extends Person {

    private int recipientId;
    private String requiredBloodGroup;

    // Constructor
    public Recipient(int recipientId, String name, int age,String requiredBloodGroup) {

        super(name, age);

        this.recipientId = recipientId;
        this.requiredBloodGroup = requiredBloodGroup;
    }
    public int getRecipientId() {
        return recipientId;
    }
    public String getRequiredBloodGroup() {
        return requiredBloodGroup;
    }
    @Override
    public void displayDetails() {
        System.out.println("Recipient ID: " + recipientId);
        System.out.println("Name: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Required Blood Group: " + requiredBloodGroup);
        System.out.println("--------------------------");
    }
}
