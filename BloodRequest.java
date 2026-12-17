
public class BloodRequest {

    private int requestId;
    private String recipientName;
    private String bloodGroup;
    private String hospital;

    public BloodRequest(int requestId, String recipientName,String bloodGroup, String hospital) {
        this.requestId = requestId;
        this.recipientName = recipientName;
        this.bloodGroup = bloodGroup;
        this.hospital = hospital;
    }
    public int getRequestId() {
        return requestId;
    }
    public void displayRequest() {
        System.out.println("Request ID: " + requestId);
        System.out.println("Recipient Name: " + recipientName);
        System.out.println("Blood Group: " + bloodGroup);
        System.out.println("Hospital: " + hospital);
        System.out.println("--------------------------");
    }
}
