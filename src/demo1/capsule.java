package demo1;
import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;
	
	public class DigitalTimeCapsule {

	    static String FILE_NAME = "capsule.txt";
	    static DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd");

	    public static void main(String[] args) throws Exception {
	        Scanner sc = new Scanner(System.in);

	        System.out.println("=== DIGITAL TIME CAPSULE ===");
	        System.out.println("1. Create a new Time Capsule");
	        System.out.println("2. Open Capsule");
	        System.out.print("Choose an option: ");
	        int choice = sc.nextInt();
	        sc.nextLine();

	        if (choice == 1) {
	            createCapsule(sc);
	        } else if (choice == 2) {
	            openCapsule();
	        } else {
	            System.out.println("Invalid option!");
	        }
	    }

	    public static void createCapsule(Scanner sc) throws Exception {
	        System.out.print("Enter your message: ");
	        String message = sc.nextLine();

	        System.out.print("Enter the date to unlock (yyyy-MM-dd): ");
	        String date = sc.nextLine();

	        LocalDate futureDate = LocalDate.parse(date, dtf);

	        FileWriter fw = new FileWriter(FILE_NAME);
	        fw.write(futureDate.toString() + "\n");
	        fw.write(message);
	        fw.close();

	        System.out.println("⏳ Time Capsule sealed! You can open it on: " + futureDate);
	    }

	    public static void openCapsule() throws Exception {
	        File file = new File(FILE_NAME);
	        if (!file.exists()) {
	            System.out.println("No time capsule found! Create one first.");
	            return;
	        }

	        BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));

	        String dateString = br.readLine();
	        LocalDate unlockDate = LocalDate.parse(dateString, dtf);
	        LocalDate today = LocalDate.now();

	        StringBuilder message = new StringBuilder();
	        String line;
	        while ((line = br.readLine()) != null) {
	            message.append(line).append("\n");
	        }
	        br.close();

	        if (today.isBefore(unlockDate)) {
	            System.out.println("🚫 You cannot open this capsule yet!");
	            System.out.println("Unlock Date: " + unlockDate);
	            System.out.println("Today: " + today);
	        } else {
	            System.out.println("🎉 Your Time Capsule Message:");
	            System.out.println("----------------------------");
	            System.out.println(message.toString());
	        }
	    }
	}



