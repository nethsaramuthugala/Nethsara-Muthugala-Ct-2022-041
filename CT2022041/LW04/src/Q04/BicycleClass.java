// Bicycle.java
public class Bicycle {

    // Data Member: Replaced the two Strings with a single Owner object
    private Owner owner;

    // Constructor: Initializes the data member
    public Bicycle() {
        // Instantiate a default Owner object
        this.owner = new Owner();
    }

    // Parameterized Constructor
    public Bicycle(String name, String num) {
        // Instantiate the Owner object using the provided parameters
        this.owner = new Owner(name, num);
    }

    // Alternative Parameterized Constructor: Accepts an Owner object directly
    public Bicycle(Owner owner) {
        this.owner = owner;
    }

    // Returns the name of this bicycle's owner
    public String getOwnerName() {
        // Delegate to the Owner object's getter
        return owner.getOwnerName();
    }

    // Assigns the name of this bicycle's owner
    public void setOwnerName(String name) {
        // Delegate to the Owner object's setter
        this.owner.setOwnerName(name);
    }

    // Returns the phone number of this bicycle's owner
    public String getPhoneNo() {
        return owner.getPhoneNo();
    }

    // Assigns the phone number of this bicycle's owner
    public void setPhoneNo(String num) {
        this.owner.setPhoneNo(num);
    }

    // Getter for the entire Owner object
    public Owner getOwner() {
        return owner;
    }

    // Setter for the entire Owner object
    public void setOwner(Owner owner) {
        this.owner = owner;
    }
}