import java.util.ArrayList;
import java.util.Scanner;

// -------------------- Donation Record Class --------------------
class Donation {
    String donorName;
    String donorPhone;
    String doneeName;
    double amount;

    Donation(String donorName, String donorPhone, String doneeName, double amount) {
        this.donorName = donorName;
        this.donorPhone = donorPhone;
        this.doneeName = doneeName;
        this.amount = amount;
    }

    public String toString() {
        return "Donor: " + donorName + " (" + donorPhone + ") | Donee: " + doneeName + " | Amount: ₹" + amount;
    }
}

// -------------------- Donee Class --------------------
class Donee {
    String name;
    double moneyRequired;
    String purpose;
    String phone;
    boolean receivedStatus;
    double receivedAmount;

    Donee(String name, double moneyRequired, String purpose, String phone) {
        this.name = name;
        this.moneyRequired = moneyRequired;
        this.purpose = purpose;
        this.phone = phone;
        this.receivedStatus = false;
        this.receivedAmount = 0;
    }

    public void updateStatus() {
        receivedStatus = receivedAmount >= moneyRequired;
    }

    public double remainingAmount() {
        return moneyRequired - receivedAmount;
    }

    public String toString() {
        updateStatus();
        return "Name: " + name +
                ", Required: ₹" + moneyRequired +
                ", Received: ₹" + receivedAmount +
                ", Need More: ₹" + remainingAmount() +
                ", Purpose: " + purpose +
                ", Phone: " + phone +
                ", Status (Received?): " + receivedStatus;
    }
}

// -------------------- Donor Class --------------------
class Donor {
    String name;
    String phone;

    Donor(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }
}

// -------------------- Main Program --------------------
public class Main {

    static ArrayList<Donee> doneeList = new ArrayList<>();
    static ArrayList<Donor> donorList = new ArrayList<>();
    static ArrayList<Donation> donationHistory = new ArrayList<>();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n========== DONATION SYSTEM ==========");
            System.out.println("1. Donee");
            System.out.println("2. Donor");
            System.out.println("3. Manager");
            System.out.println("4. Exit");

            int choice = readInt(sc, "Enter choice: ");

            if (choice == 1) {
                doneeModule(sc);
            } else if (choice == 2) {
                donorModule(sc);
            } else if (choice == 3) {
                managerModule(sc);
            } else if (choice == 4) {
                System.out.println(" Thank you for using the system!");
                break;
            } else {
                System.out.println(" Invalid choice. Please enter 1 to 4 only.");
            }
        }

        sc.close();
    }

    // ==================== DONEE MODULE ====================
    public static void doneeModule(Scanner sc) {

        System.out.println("\n========== DONEE MODULE ==========");
        String phone = readNonEmptyString(sc, "Enter your Phone Number: ");

        Donee currentDonee = findDoneeByPhone(phone);

        // If new Donee -> ask details
        if (currentDonee == null) {
            System.out.println("You are a NEW Donee. Please fill your details.");

            String name = readNonEmptyString(sc, "Enter Name: ");
            double moneyReq = readDouble(sc, "Enter Money Required: ");
            while (moneyReq <= 0) {
                System.out.println(" Money Required must be greater than 0.");
                moneyReq = readDouble(sc, "Enter Money Required: ");
            }

            String purpose = readNonEmptyString(sc, "Enter Purpose (How will you use the money?): ");

            currentDonee = new Donee(name, moneyReq, purpose, phone);
            doneeList.add(currentDonee);

            System.out.println("\n Donee Registered Successfully!");
            System.out.println("Initial Status (Received?) = false");
        } else {
            System.out.println(" Welcome back, " + currentDonee.name + "!");
        }

        while (true) {
            System.out.println("\n------ DONEE OPTIONS ------");
            System.out.println("1. Check Status");
            System.out.println("2. Back");

            int choice = readInt(sc, "Enter choice: ");

            if (choice == 1) {
                checkDoneeStatus(currentDonee);
            } else if (choice == 2) {
                return;
            } else {
                System.out.println("Invalid choice. Please enter 1 or 2.");
            }
        }
    }

    public static Donee findDoneeByPhone(String phone) {
        for (Donee d : doneeList) {
            if (d.phone.equals(phone)) {
                return d;
            }
        }
        return null;
    }

    public static void checkDoneeStatus(Donee d) {
        d.updateStatus();

        System.out.println("\n------ DONEE STATUS ------");
        System.out.println("Name: " + d.name);
        System.out.println("Phone: " + d.phone);
        System.out.println("Money Required: ₹" + d.moneyRequired);
        System.out.println("Money Received Till Now: ₹" + d.receivedAmount);
        System.out.println("Remaining Amount Needed: ₹" + d.remainingAmount());
        System.out.println("Status (Received?): " + d.receivedStatus);
    }

    // ==================== DONOR MODULE ====================
    public static void donorModule(Scanner sc) {

        System.out.println("\n========== DONOR MODULE ==========");
        String phone = readNonEmptyString(sc, "Enter your Phone Number: ");

        Donor currentDonor = findDonorByPhone(phone);

        // If new Donor -> ask name
        if (currentDonor == null) {
            System.out.println(" You are a NEW Donor. Please enter your details.");
            String name = readNonEmptyString(sc, "Enter Donor Name: ");
            currentDonor = new Donor(name, phone);
            donorList.add(currentDonor);
            System.out.println(" Donor Registered Successfully!");
        } else {
            System.out.println(" Welcome back, " + currentDonor.name + "!");
        }

        while (true) {
            System.out.println("\n------ DONOR OPTIONS ------");
            System.out.println("1. Donate Money");
            System.out.println("2. History");
            System.out.println("3. Back");

            int choice = readInt(sc, "Enter choice: ");

            if (choice == 1) {
                donateMoney(sc, currentDonor);
            } else if (choice == 2) {
                donorHistory(currentDonor);
            } else if (choice == 3) {
                return;
            } else {
                System.out.println(" Invalid choice. Please enter 1 to 3 only.");
            }
        }
    }

    public static Donor findDonorByPhone(String phone) {
        for (Donor d : donorList) {
            if (d.phone.equals(phone)) {
                return d;
            }
        }
        return null;
    }

    public static void donateMoney(Scanner sc, Donor donor) {

        if (doneeList.size() == 0) {
            System.out.println(" No donees available currently!");
            return;
        }

        System.out.println("\n------ DONEE LIST ------");
        for (int i = 0; i < doneeList.size(); i++) {
            Donee d = doneeList.get(i);
            System.out.println((i + 1) + ". " + d.toString());
        }

        int doneeChoice = readInt(sc, "\nEnter Donee Number to Donate: ");

        if (doneeChoice < 1 || doneeChoice > doneeList.size()) {
            System.out.println(" Invalid donee selection!");
            return;
        }

        Donee selectedDonee = doneeList.get(doneeChoice - 1);

        double amount = readDouble(sc, "Enter amount to donate: ₹");
        if (amount <= 0) {
            System.out.println(" Invalid donation amount! Must be > 0");
            return;
        }

        selectedDonee.receivedAmount += amount;
        selectedDonee.updateStatus();

        Donation donation = new Donation(donor.name, donor.phone, selectedDonee.name, amount);
        donationHistory.add(donation);

        System.out.println(" Donation Successful!");
        System.out.println("Donee: " + selectedDonee.name + " received ₹" + amount);
    }

    public static void donorHistory(Donor donor) {
        System.out.println("\n------ DONOR HISTORY ------");

        boolean found = false;
        for (Donation d : donationHistory) {
            if (d.donorPhone.equals(donor.phone)) {
                System.out.println(d.toString());
                found = true;
            }
        }

        if (!found) {
            System.out.println(" No donation history found for this donor.");
        }
    }

    // ==================== MANAGER MODULE ====================
    public static void managerModule(Scanner sc) {

        System.out.println("\n========== MANAGER LOGIN ==========");
        String pass = readNonEmptyString(sc, "Enter Manager Password: ");

        try {
            if (!pass.equals("admin@123")) {
                System.out.println(" Wrong Password! Access Denied.");
                return;
            }

            System.out.println("\n Access Granted!");

            System.out.println("\n------ MANAGER REPORT ------");
            System.out.println("Total Donees: " + doneeList.size());
            System.out.println("Total Donors: " + donorList.size());
            System.out.println("Total Donations: " + donationHistory.size());

            System.out.println("\n------ FULL DONATION HISTORY ------");
            if (donationHistory.size() == 0) {
                System.out.println("No donations yet.");
            } else {
                for (Donation d : donationHistory) {
                    System.out.println(d.toString());
                }
            }

        } catch (Exception e) {
            System.out.println(" Error occurred in manager module: " + e.getMessage());
        }
    }

    // ==================== INPUT HELPERS (Exception Handling) ====================
    public static int readInt(Scanner sc, String msg) {
        while (true) {
            System.out.print(msg);
            try {
                int num = sc.nextInt();
                return num;
            } catch (NumberFormatException e) {
                System.out.println(" Invalid input! Please enter a number only.");
            } catch (Exception e) {
                System.out.println(" Something went wrong! Try again.");
            }
        }
    }

    public static double readDouble(Scanner sc, String msg) {
        while (true) {
            System.out.print(msg);
            try {
                double num = Double.parseDouble(sc.nextLine().trim());
                return num;
            } catch (NumberFormatException e) {
                System.out.println(" Invalid input! Please enter a valid number.");
            } catch (Exception e) {
                System.out.println(" Something went wrong! Try again.");
            }
        }
    }

    public static String readNonEmptyString(Scanner sc, String msg) {
        while (true) {
            System.out.print(msg);
            try {
                String input = sc.nextLine();
                if (input == null || input.trim().isEmpty()) {
                    System.out.println(" Input cannot be empty. Try again.");
                } else {
                    return input.trim();
                }
            } catch (Exception e) {
                System.out.println(" Something went wrong! Try again.");
            }
        }
    }
}
