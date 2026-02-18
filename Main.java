package com.shamini.traffic;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ArrayList<TrafficData> trafficHistory = new ArrayList<>();

        int highCount = 0;
        int mediumCount = 0;
        int lowCount = 0;

        System.out.println("=== Smart Traffic Management System ===");

        while (true) {

            System.out.print("\nEnter Time of Day (Morning/Afternoon/Evening/Night): ");
            String time = scanner.nextLine();

            System.out.print("Enter Day Type (Weekday/Weekend): ");
            String day = scanner.nextLine();

            System.out.print("Enter Vehicle Count: ");
            int vehicles = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Enter Weather (Clear/Rainy): ");
            String weather = scanner.nextLine();

            TrafficData data = new TrafficData(time, day, vehicles, weather);
            trafficHistory.add(data);

            TrafficPredictor predictor = new TrafficPredictor();
            String trafficLevel = predictor.predictTrafficLevel(data);

            // Count traffic types
            if (trafficLevel.equals("High Traffic")) {
                highCount++;
            } else if (trafficLevel.equals("Medium Traffic")) {
                mediumCount++;
            } else {
                lowCount++;
            }

            System.out.println("\nPredicted Traffic Level: " + trafficLevel);

            OptimizationEngine engine = new OptimizationEngine();
            engine.suggestOptimization(trafficLevel);

            System.out.print("\nDo you want to enter another record? (yes/no): ");
            String choice = scanner.nextLine();

            if (!choice.equalsIgnoreCase("yes")) {
                break;
            }
        }

        System.out.println("\n=== Traffic Summary Report ===");
        System.out.println("Total Records: " + trafficHistory.size());
        System.out.println("High Traffic Cases: " + highCount);
        System.out.println("Medium Traffic Cases: " + mediumCount);
        System.out.println("Low Traffic Cases: " + lowCount);

        System.out.println("\nSystem shutting down...");
        scanner.close();
    }
}
