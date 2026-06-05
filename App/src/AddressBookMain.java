import java.util.*;
import java.util.stream.Collectors;

public class AddressBookMain {

    private static Scanner scanner = new Scanner(System.in);
    private static Map<String, AddressBook> addressBooks = new HashMap<>();

    public static void main(String[] args) {

        System.out.println("Welcome to Address Book");

        while (true) {
            System.out.println("\n===== ADDRESS BOOK MENU =====");
            System.out.println("1. Create Address Book");
            System.out.println("2. Add Contact");
            System.out.println("3. Edit Contact");
            System.out.println("4. Delete Contact");
            System.out.println("5. Display Contacts");
            System.out.println("6. Search Person by City");
            System.out.println("7. Search Person by State");
            System.out.println("8. View Persons by City");
            System.out.println("9. View Persons by State");
            System.out.println("10. Count Persons by City");
            System.out.println("11. Count Persons by State");
            System.out.println("12. Exit");

            System.out.print("Enter Choice: ");
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    createAddressBook();
                    break;
                case 2:
                    addContact();
                    break;
                case 3:
                    editContact();
                    break;
                case 4:
                    deleteContact();
                    break;
                case 5:
                    displayContacts();
                    break;
                case 6:
                    searchByCity();
                    break;
                case 7:
                    searchByState();
                    break;
                case 8:
                    viewPersonsByCity();
                    break;
                case 9:
                    viewPersonsByState();
                    break;
                case 10:
                    countByCity();
                    break;
                case 11:
                    countByState();
                    break;
                case 12:
                    System.out.println("Thank You");
                    System.exit(0);
                default:
                    System.out.println("Invalid Choice");
            }
        }
    }

    private static void createAddressBook() {
        System.out.print("Enter Address Book Name: ");
        String name = scanner.nextLine();

        if (addressBooks.containsKey(name)) {
            System.out.println("Address Book already exists!");
            return;
        }

        addressBooks.put(name, new AddressBook(name));
        System.out.println("Address Book Created Successfully");
    }

    private static AddressBook getAddressBook() {
        System.out.print("Enter Address Book Name: ");
        String name = scanner.nextLine();

        AddressBook book = addressBooks.get(name);

        if (book == null) {
            System.out.println("Address Book Not Found!");
        }

        return book;
    }

    private static Contact createContact() {

        System.out.print("First Name: ");
        String firstName = scanner.nextLine();

        System.out.print("Last Name: ");
        String lastName = scanner.nextLine();

        System.out.print("Address: ");
        String address = scanner.nextLine();

        System.out.print("City: ");
        String city = scanner.nextLine();

        System.out.print("State: ");
        String state = scanner.nextLine();

        System.out.print("Zip: ");
        String zip = scanner.nextLine();

        System.out.print("Phone Number: ");
        String phone = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        return new Contact(firstName, lastName, address,
                city, state, zip, phone, email);
    }

    private static void addContact() {
        AddressBook book = getAddressBook();

        if (book != null) {
            book.addContact(createContact());
        }
    }

    private static void editContact() {
        AddressBook book = getAddressBook();

        if (book == null)
            return;

        System.out.print("Enter First Name to Edit: ");
        String name = scanner.nextLine();

        Contact contact = book.findContact(name);

        if (contact == null) {
            System.out.println("Contact Not Found");
            return;
        }

        System.out.println("Enter New Details");

        System.out.print("Address: ");
        contact.setAddress(scanner.nextLine());

        System.out.print("City: ");
        contact.setCity(scanner.nextLine());

        System.out.print("State: ");
        contact.setState(scanner.nextLine());

        System.out.print("Zip: ");
        contact.setZip(scanner.nextLine());

        System.out.print("Phone: ");
        contact.setPhoneNumber(scanner.nextLine());

        System.out.print("Email: ");
        contact.setEmail(scanner.nextLine());

        System.out.println("Contact Updated Successfully");
    }

    private static void deleteContact() {
        AddressBook book = getAddressBook();

        if (book == null)
            return;

        System.out.print("Enter First Name to Delete: ");
        String name = scanner.nextLine();

        book.deleteContact(name);
    }

    private static void displayContacts() {
        AddressBook book = getAddressBook();

        if (book != null) {
            book.displayContacts();
        }
    }

    // UC7 Search Person by City
    private static void searchByCity() {
        System.out.print("Enter City: ");
        String city = scanner.nextLine();

        addressBooks.values().stream()
                .flatMap(book -> book.getContacts().stream())
                .filter(contact -> contact.getCity().equalsIgnoreCase(city))
                .forEach(System.out::println);
    }

    // UC7 Search Person by State
    private static void searchByState() {
        System.out.print("Enter State: ");
        String state = scanner.nextLine();

        addressBooks.values().stream()
                .flatMap(book -> book.getContacts().stream())
                .filter(contact -> contact.getState().equalsIgnoreCase(state))
                .forEach(System.out::println);
    }

    // UC8
    private static void viewPersonsByCity() {
        Map<String, List<Contact>> cityMap =
                addressBooks.values().stream()
                        .flatMap(book -> book.getContacts().stream())
                        .collect(Collectors.groupingBy(Contact::getCity));

        cityMap.forEach((city, contacts) -> {
            System.out.println("\nCity : " + city);
            contacts.forEach(System.out::println);
        });
    }

    // UC8
    private static void viewPersonsByState() {
        Map<String, List<Contact>> stateMap =
                addressBooks.values().stream()
                        .flatMap(book -> book.getContacts().stream())
                        .collect(Collectors.groupingBy(Contact::getState));

        stateMap.forEach((state, contacts) -> {
            System.out.println("\nState : " + state);
            contacts.forEach(System.out::println);
        });
    }

    // UC9 & UC10
    private static void countByCity() {
        Map<String, Long> cityCount =
                addressBooks.values().stream()
                        .flatMap(book -> book.getContacts().stream())
                        .collect(Collectors.groupingBy(
                                Contact::getCity,
                                Collectors.counting()));

        cityCount.forEach((city, count) ->
                System.out.println(city + " : " + count));
    }

    private static void countByState() {
        Map<String, Long> stateCount =
                addressBooks.values().stream()
                        .flatMap(book -> book.getContacts().stream())
                        .collect(Collectors.groupingBy(
                                Contact::getState,
                                Collectors.counting()));

        stateCount.forEach((state, count) ->
                System.out.println(state + " : " + count));
    }
}

class AddressBook {

    private String name;
    private List<Contact> contacts;

    public AddressBook(String name) {
        this.name = name;
        this.contacts = new ArrayList<>();
    }

    public void addContact(Contact contact) {

        boolean duplicate = contacts.stream()
                .anyMatch(c -> c.equals(contact));

        if (duplicate) {
            System.out.println("Duplicate Contact Not Allowed");
            return;
        }

        contacts.add(contact);
        System.out.println("Contact Added Successfully");
    }

    public Contact findContact(String firstName) {
        return contacts.stream()
                .filter(c -> c.getFirstName()
                        .equalsIgnoreCase(firstName))
                .findFirst()
                .orElse(null);
    }

    public void deleteContact(String firstName) {
        Contact contact = findContact(firstName);

        if (contact != null) {
            contacts.remove(contact);
            System.out.println("Contact Deleted Successfully");
        } else {
            System.out.println("Contact Not Found");
        }
    }

    public void displayContacts() {
        if (contacts.isEmpty()) {
            System.out.println("No Contacts Available");
            return;
        }

        contacts.forEach(System.out::println);
    }

    public List<Contact> getContacts() {
        return contacts;
    }

    public String getName() {
        return name;
    }
}

class Contact {

    private String firstName;
    private String lastName;
    private String address;
    private String city;
    private String state;
    private String zip;
    private String phoneNumber;
    private String email;

    public Contact(String firstName, String lastName,
                   String address, String city,
                   String state, String zip,
                   String phoneNumber, String email) {

        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.city = city;
        this.state = state;
        this.zip = zip;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    // Duplicate check using First + Last Name
    @Override
    public boolean equals(Object obj) {

        if (this == obj)
            return true;

        if (!(obj instanceof Contact))
            return false;

        Contact contact = (Contact) obj;

        return firstName.equalsIgnoreCase(contact.firstName)
                && lastName.equalsIgnoreCase(contact.lastName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                firstName.toLowerCase(),
                lastName.toLowerCase());
    }

    @Override
    public String toString() {
        return "\nFirst Name : " + firstName +
                "\nLast Name : " + lastName +
                "\nAddress : " + address +
                "\nCity : " + city +
                "\nState : " + state +
                "\nZip : " + zip +
                "\nPhone : " + phoneNumber +
                "\nEmail : " + email;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getCity() {
        return city;
    }

    public String getState() {
        return state;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void setState(String state) {
        this.state = state;
    }

    public void setZip(String zip) {
        this.zip = zip;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}