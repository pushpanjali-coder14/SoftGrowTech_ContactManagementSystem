import java.util.ArrayList;
import java.util.Scanner;

class Contact {
    String name;
    String phone;
    
    Contact(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }
}

public class ContactManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Contact> contacts = new ArrayList<>();
        int choice;
        
        do {
            System.out.println("\n--- Contact Management System ---");
            System.out.println("1. Add Contact");
            System.out.println("2. Display Contacts");
            System.out.println("3. Search Contact");
            System.out.println("4. Delete Contact");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // buffer clear
            
            switch(choice) {
                case 1:
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Phone: ");
                    String phone = sc.nextLine();
                    contacts.add(new Contact(name, phone));
                    System.out.println("Contact Added!");
                    break;
                    
                case 2:
                    System.out.println("\n--- Contact List ---");
                    for(Contact c : contacts) {
                        System.out.println("Name: " + c.name + " | Phone: " + c.phone);
                    }
                    break;
                    
                case 3:
                    System.out.print("Enter name to search: ");
                    String searchName = sc.nextLine();
                    for(Contact c : contacts) {
                        if(c.name.equalsIgnoreCase(searchName)) {
                            System.out.println("Found: " + c.name + " - " + c.phone);
                        }
                    }
                    break;
                    
                case 4:
                    System.out.print("Enter name to delete: ");
                    String deleteName = sc.nextLine();
                    contacts.removeIf(c -> c.name.equalsIgnoreCase(deleteName));
                    System.out.println("Contact Deleted!");
                    break;
            }
        } while(choice != 5);
        
        System.out.println("Exiting...");
        sc.close();
    }
}