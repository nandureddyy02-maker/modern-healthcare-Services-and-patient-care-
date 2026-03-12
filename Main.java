import java.util.*;

// User Authentication System
class AuthSystem {

    HashMap<String, String> users = new HashMap<>();

    boolean register(String username, String password) {

        if (users.containsKey(username)) {
            System.out.println("Username already exists!");
            return false;
        }

        users.put(username, password);
        System.out.println("Registration successful!");
        return true;
    }

    boolean login(String username, String password) {

        if (users.containsKey(username) && users.get(username).equals(password)) {
            System.out.println("Login successful!");
            return true;
        }

        System.out.println("Invalid username or password!");
        return false;
    }
}

// Patient Queue
class PatientQueue {

    LinkedList<String> queue = new LinkedList<>();

    void addPatient(String name) {
        queue.add(name);
        System.out.println("Patient added: " + name);
    }

    void servePatient() {
        if (!queue.isEmpty()) {
            System.out.println("Serving patient: " + queue.removeFirst());
        } else {
            System.out.println("Queue is empty");
        }
    }

    void displayQueue() {
        System.out.println("Current Queue: " + queue);
    }
}

// Emergency System
class EmergencySystem {

    PriorityQueue<String> pq = new PriorityQueue<>();

    void addEmergency(String msg) {
        pq.add(msg);
        System.out.println("Emergency added");
    }

    void handleEmergency() {
        if (!pq.isEmpty()) {
            System.out.println("Handling emergency: " + pq.poll());
        } else {
            System.out.println("No emergency cases");
        }
    }
}

// Health Tips
class HealthTips {

    HashMap<Integer, String> tips = new HashMap<>();

    HealthTips() {
        tips.put(1, "Drink more water");
        tips.put(2, "Exercise daily");
        tips.put(3, "Eat healthy food");
        tips.put(4, "Sleep well");
        tips.put(5, "Avoid junk food");
    }

    void showTip(int id) {
        if (tips.containsKey(id)) {
            System.out.println("Health Tip: " + tips.get(id));
        } else {
            System.out.println("Invalid tip number");
        }
    }
}

// Sorting and Searching
class SortingSearching {

    void bubbleSort(int arr[]) {

        for (int i = 0; i < arr.length - 1; i++) {

            for (int j = 0; j < arr.length - i - 1; j++) {

                if (arr[j] > arr[j + 1]) {

                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;

                }
            }
        }

        System.out.println("Sorted Array: " + Arrays.toString(arr));
    }

    void linearSearch(int arr[], int key) {

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == key) {
                System.out.println("Element found at index: " + i);
                return;
            }
        }

        System.out.println("Element not found");
    }
}

// Main Class
public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        AuthSystem auth = new AuthSystem();
        PatientQueue patientQueue = new PatientQueue();
        EmergencySystem es = new EmergencySystem();
        HealthTips ht = new HealthTips();
        SortingSearching ss = new SortingSearching();

        boolean loggedIn = false;

        // Login/Register Menu
        while (!loggedIn) {

            System.out.println("\n--- LOGIN SYSTEM ---");
            System.out.println("1 Register");
            System.out.println("2 Login");

            int option = sc.nextInt();
            sc.nextLine();

            System.out.print("Username: ");
            String username = sc.nextLine();

            System.out.print("Password: ");
            String password = sc.nextLine();

            if (option == 1) {
                auth.register(username, password);
            } else if (option == 2) {
                loggedIn = auth.login(username, password);
            } else {
                System.out.println("Invalid option");
            }
        }

        int choice;

        do {

            System.out.println("\n----- HOSPITAL MANAGEMENT SYSTEM -----");
            System.out.println("1 Add Patient");
            System.out.println("2 Serve Patient");
            System.out.println("3 Display Queue");
            System.out.println("4 Add Emergency");
            System.out.println("5 Handle Emergency");
            System.out.println("6 View Health Tip");
            System.out.println("7 Sorting");
            System.out.println("8 Searching");
            System.out.println("0 Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    sc.nextLine();
                    System.out.print("Enter patient name: ");
                    String name = sc.nextLine();
                    patientQueue.addPatient(name);
                    break;

                case 2:
                    patientQueue.servePatient();
                    break;

                case 3:
                    patientQueue.displayQueue();
                    break;

                case 4:
                    sc.nextLine();
                    System.out.print("Enter emergency message: ");
                    String msg = sc.nextLine();
                    es.addEmergency(msg);
                    break;

                case 5:
                    es.handleEmergency();
                    break;

                case 6:
                    System.out.print("Enter tip number (1-5): ");
                    int tip = sc.nextInt();
                    ht.showTip(tip);
                    break;

                case 7:
                    System.out.print("Enter number of elements: ");
                    int n = sc.nextInt();

                    int arr[] = new int[n];

                    System.out.println("Enter elements:");

                    for (int i = 0; i < n; i++) {
                        arr[i] = sc.nextInt();
                    }

                    ss.bubbleSort(arr);
                    break;

                case 8:
                    System.out.print("Enter number of elements: ");
                    int m = sc.nextInt();

                    int arr2[] = new int[m];

                    System.out.println("Enter elements:");

                    for (int i = 0; i < m; i++) {
                        arr2[i] = sc.nextInt();
                    }

                    System.out.print("Enter element to search: ");
                    int key = sc.nextInt();

                    ss.linearSearch(arr2, key);
                    break;

                case 0:
                    System.out.println("Program ended");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 0);

        sc.close();
    }
}