package view;

import java.util.List;
import java.util.Scanner;
import model.CampusEvent;
import model.Participant;

public class ConsoleView {
    private final Scanner scanner;

    public ConsoleView(){
        scanner = new Scanner(System.in);
    }

    public int showMenu() {
        System.out.println("\n ==== Services ==== ");
        System.out.println("1) Create Event");
        System.out.println("2) Open Event");
        System.out.println("3) Close Event");
        System.out.println("4) Cancel Event");
        System.out.println("5) List Events");
        System.out.println("6) Search Events");
        System.out.println("7) Add Participant");
        System.out.println("8) Register");
        System.out.println("9) Cancel Registration");
        System.out.println("10) Change Policy");
        System.out.println("11) Show Participants");
        System.out.println("12) Show Logs");
        System.out.println("13) Show Notifications");
        System.out.println("14) Show History");
        System.out.println("15) Undo");
        System.out.println("0) Exit");
        return promptInt("Choice");
    }

    public String prompt(String label) {
        System.out.print(label + ": ");
        return scanner.nextLine().trim();
    }

    public int promptInt(String label) {
        while (true) {
            try {
                System.out.print(label + ": ");
                return Integer.parseInt(scanner.nextLine().trim()); //parsing string to int
            } catch (NumberFormatException e) {
                showError("Please enter a number.");
            }
        }
    }

    public void showEvents(List<CampusEvent> events) {
        System.out.println("\nEvents: ");
        if (events.isEmpty()) {
            System.out.println("Nothing to show.");
        }
        for(CampusEvent e : events){
            System.out.println(e.getId() + "- " + e.getTitle() + ", " + e.getStatus() + ", " + e.getDate() +
                    ", " + e.getPolicy().getName() + ", seats left: " + e.getAvailableSeats()+ "/" + e.getCapacity());
        }
    }

    public void showParticipants(List<Participant> list) {
        System.out.println("\nParticipants: ");
        if (list.isEmpty()) {
            System.out.println("Nothing to show.");
        }
        for(Participant p : list){
            System.out.println(p.getId() + "- " + p.getName() + ", " + p.getRole());
        }
    }

    public void showNotifications(List<String> msgs) {
        System.out.println("\nNotifications: ");
        if (msgs.isEmpty()) {
            System.out.println("Nothing to show.");
        }
        for(String s : msgs) {
            System.out.println(s);
        }
    }

    public void showLogs(List<String> logs) {
        System.out.println("\nLogs: ");
        if (logs.isEmpty()) {
            System.out.println("Nothing to show.");
        }
        for(String l : logs) {
            System.out.println(l);
        }
    }

    public void showHistory(List<String> history) {
        System.out.println("\nHistory: ");
        if (history.isEmpty()) {
            System.out.println("Nothing to show.");
        }
        for(String h : history) {
            System.out.println(h);
        }
    }

    public void showMessage(String msg) {
        System.out.println(msg);
    }

    public void showError(String msg) {
        System.out.println("ERROR: " + msg);
    }

    public void close() {
        scanner.close();
    }
}
