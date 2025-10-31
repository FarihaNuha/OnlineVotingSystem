// VoterLinkedList class to manage the linked list of voters
public class VoterLinkedList {
    public static Voter head;

    public VoterLinkedList() {}

    // Insert a new voter at the end of the linked list
    public static void insert(String nidNumber, String name, String dateOfBirth, String gender, String address, String phoneNumber) {
        Voter newVoter = new Voter(nidNumber, name, dateOfBirth, gender, address, phoneNumber);
        if (head == null) {
            head = newVoter;
        } else {
            Voter current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newVoter;
        }
    }

    // Display all voters in the linked list
    public static void display() {
        System.out.println("Voter Information:");
        Voter current = head;
        while (current != null) {
            System.out.println("NID Number: " + current.nidNumber);
            System.out.println("Name: " + current.name);
            System.out.println("Date of Birth: " + current.dateOfBirth);
            System.out.println("Gender: " + current.gender);
            System.out.println("Address: " + current.address);
            System.out.println("Phone Number: " + current.phoneNumber);
            System.out.println();
            current = current.next;
        }
    }
}