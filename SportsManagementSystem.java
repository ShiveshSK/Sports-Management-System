
import java.util.ArrayList;
import java.util.Scanner;

// Parent class
class Person {
    protected String name;
    protected int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

// Player class inherits Person
class Player extends Person {
    private int playerId;
    private String sport;
    private String position;

    Player(int playerId, String name, int age, String sport, String position) {
        super(name, age);
        this.playerId = playerId;
        this.sport = sport;
        this.position = position;
    }

    int getPlayerId() {
        return playerId;
    }

    void displayDetails() {
        System.out.println("\nPlayer ID: " + playerId);
        super.displayDetails();
        System.out.println("Sport: " + sport);
        System.out.println("Position: " + position);
    }
}

// Coach class inherits Person
class Coach extends Person {
    private String specialization;

    Coach(String name, int age, String specialization) {
        super(name, age);
        this.specialization = specialization;
    }

    void displayDetails() {
        System.out.println("\nCoach Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Specialization: " + specialization);
    }
}

// Sports management class
class SportsManagement {
    private ArrayList<Player> players = new ArrayList<>();
    private ArrayList<Coach> coaches = new ArrayList<>();
    private Scanner sc;

    SportsManagement(Scanner sc) {
        this.sc = sc;
    }

    // Register a new player
    void addPlayer() {
        System.out.print("Enter Player ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Player p : players) {
            if (p.getPlayerId() == id) {
                System.out.println("Player ID already exists!");
                return;
            }
        }

        System.out.print("Enter Player Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Sport: ");
        String sport = sc.nextLine();

        System.out.print("Enter Position: ");
        String position = sc.nextLine();

        players.add(new Player(id, name, age, sport, position));

        System.out.println("Player registered successfully!");
    }

    // Add a coach
    void addCoach() {
        sc.nextLine();

        System.out.print("Enter Coach Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Coach Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Specialization: ");
        String specialization = sc.nextLine();

        coaches.add(new Coach(name, age, specialization));

        System.out.println("Coach added successfully!");
    }

    // Display all players
    void displayPlayers() {
        if (players.isEmpty()) {
            System.out.println("No players registered yet.");
            return;
        }

        System.out.println("\n===== PLAYER DETAILS =====");

        for (Player p : players) {
            p.displayDetails();
        }
    }

    // Display all coaches
    void displayCoaches() {
        if (coaches.isEmpty()) {
            System.out.println("No coaches registered yet.");
            return;
        }

        System.out.println("\n===== COACH DETAILS =====");

        for (Coach c : coaches) {
            c.displayDetails();
        }
    }

    // Search for a player
    void searchPlayer() {
        System.out.print("Enter Player ID to search: ");
        int id = sc.nextInt();

        for (Player p : players) {
            if (p.getPlayerId() == id) {
                System.out.println("Player found!");
                p.displayDetails();
                return;
            }
        }

        System.out.println("Player not found.");
    }

    // Main menu
    void startSystem() {
        int choice;

        do {
            System.out.println("\n================================");
            System.out.println("     SPORTS MANAGEMENT SYSTEM");
            System.out.println("================================");
            System.out.println("1. Register Player");
            System.out.println("2. Add Coach");
            System.out.println("3. View All Players");
            System.out.println("4. View All Coaches");
            System.out.println("5. Search Player");
            System.out.println("6. Exit");
            System.out.println("================================");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addPlayer();
                    break;

                case 2:
                    addCoach();
                    break;

                case 3:
                    displayPlayers();
                    break;

                case 4:
                    displayCoaches();
                    break;

                case 5:
                    searchPlayer();
                    break;

                case 6:
                    System.out.println("Thank you for using Sports Management System!");
                    System.out.println("Keep playing and stay active!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 6);
    }
}

// Main class
public class SportsManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        SportsManagement system = new SportsManagement(sc);

        System.out.println("Welcome to the Sports Management Portal!");
        system.startSystem();

        sc.close();
    }
}
