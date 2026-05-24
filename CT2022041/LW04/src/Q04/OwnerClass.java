// Owner.java
public class Owner {
    private String ownerName;
    private String phoneNo;

    // No-Arg Constructor
    public Owner() {
        this.ownerName = "Unknown";
        this.phoneNo = "Unknown";
    }

    // Parameterized Constructor
    public Owner(String ownerName, String phoneNo) {
        this.ownerName = ownerName;
        this.phoneNo = phoneNo;
    }

    // Getters and Setters
    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public String getPhoneNo() {
        return phoneNo;
    }

    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }
}