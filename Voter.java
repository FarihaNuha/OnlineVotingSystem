import java.util.*;

// Voter class to store voter information
class Voter {
    String nidNumber;
    String name;
    String dateOfBirth;
    String gender;
    String address;
    String phoneNumber;
    Voter next;

    public Voter(String nidNumber, String name, String dateOfBirth, String gender, String address, String phoneNumber) {
        this.nidNumber = nidNumber;
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.gender = gender;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.next = null;
    }
}