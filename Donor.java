

public class Donor extends Person {

    private int donorId;
    private String bloodGroup;

    // Constructor
    public Donor(int donorId, String name, int age,String bloodGroup) {

        super(name, age);

        this.donorId = donorId;
        this.bloodGroup = bloodGroup;
    }
    public int getDonorId() {
        return donorId;
    }
    public String getBloodGroup() {
        return bloodGroup;
    }
    public void setBloodGroup(String bloodGroup) {
        this.bloodGroup = bloodGroup;
    }
    // Method overriding
    @Override
    public void displayDetails() {
        System.out.println("Donor ID: " + donorId);
        System.out.println("Name: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Blood Group: " + bloodGroup);
        System.out.println("--------------------------");
    }
}
