package project.java;
import java.util.Scanner;

public class TemperatureMonitor {
	 public static void playAlarm() {
	        System.out.println("⚠️ Press ENTER to stop alarm...");

	        Thread alarmThread = new Thread(() -> {
	            try {
	                while (!Thread.currentThread().isInterrupted()) {
	                    System.out.print("\007");
	                    Thread.sleep(800);
	                }
	            } catch (InterruptedException e) {}
	        });

	        alarmThread.start();

	        try {
	            System.in.read();
	        } catch (Exception e) {}

	        alarmThread.interrupt();
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        double[] temp = new double[24]; 
	        int count = 0;

	        double prev = 0;
	        boolean hasPrev = false;

	        int highAlertCount = 0;
	        int lowAlertCount = 0;
	        double maxTemp = -1000;

	        System.out.println("Enter temperature readings:");

	        for (int i = 0; i < 24; i++) {
	            System.out.print("Hour " + String.format("%02d:00", i) + " - ");

	            if (!sc.hasNextDouble()) {
	                System.out.println("Invalid input! Enter number.");
	                sc.next();
	                i--;
	                continue;
	            }

	            double current = sc.nextDouble();

	            if (current < -50 || current > 100) {
	                System.out.println("Invalid range!");
	                i--;
	                continue;
	            }

	            temp[i] = current;
	            count++;

	            
	            if (current > maxTemp) maxTemp = current;

	            
	            if (current < 13) {
	                System.out.println("🔵 LOW Temp Alert at "
	                        + String.format("%02d:00 (%.1f°C)", i, current));
	                lowAlertCount++;
	                playAlarm();
	            }

	           
	            if (hasPrev && prev > 38.5 && current > 38.5) {
	                System.out.println("🔴 HIGH Temp Alert at "
	                        + String.format("%02d:00 (%.1f°C)", i - 1, prev)
	                        + " and "
	                        + String.format("%02d:00 (%.1f°C)", i, current));
	                highAlertCount++;
	                playAlarm();
	            }

	            prev = current;
	            hasPrev = true;
	        }

	        
	        System.out.println("\n===== SUMMARY =====");
	        System.out.println("High Alerts: " + highAlertCount);
	        System.out.println("Low Alerts: " + lowAlertCount);
	        System.out.println("Max Temp: " + maxTemp + "°C");

	        
	        int choice;
	        do {
	            System.out.println("\n===== SEARCH MENU =====");
	            System.out.println("1. Search Temperature by Time");
	            System.out.println("2. Search Time by Temperature");
	            System.out.println("3. Exit");
	            System.out.print("Enter choice: ");

	            choice = sc.nextInt();

	            switch (choice) {
	                case 1:
	                    System.out.print("Enter hour (0-23): ");
	                    int hour = sc.nextInt();

	                    if (hour >= 0 && hour < count) {
	                        System.out.println("Temperature at "
	                                + String.format("%02d:00", hour)
	                                + " = " + temp[hour] + "°C");
	                    } else {
	                        System.out.println("Invalid hour!");
	                    }
	                    break;

	                case 2:
	                    System.out.print("Enter temperature to search: ");
	                    double searchTemp = sc.nextDouble();
	                    boolean found = false;

	                    for (int i = 0; i < count; i++) {
	                        if (temp[i] == searchTemp) {
	                            System.out.println("Found at "
	                                    + String.format("%02d:00", i));
	                            found = true;
	                        }
	                    }

	                    if (!found) {
	                        System.out.println("Temperature not found.");
	                    }
	                    break;

	                case 3:
	                    System.out.println("Exiting search...");
	                    break;

	                default:
	                    System.out.println("Invalid choice!");
	            }

	        } while (choice != 3);

	        sc.close();
    }
}
