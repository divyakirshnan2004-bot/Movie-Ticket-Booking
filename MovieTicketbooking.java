package javaprojectdemo;

import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Scanner;

public class MovieTicketbooking {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Store movies and their available seats
        HashMap<String, Integer> movies = new HashMap<>();
        movies.put("avengers", 5);
        movies.put("ironman", 3);
        movies.put("spiderman", 4);

        // Store booking history
        LinkedHashSet<String> bookingHistory = new LinkedHashSet<>();

        while (true) {
            
            System.out.println("*****Movie Ticket Booking System***** ");
            System.out.println();
            System.out.println("1. Show Movies");
            System.out.println("2. Book Ticket");
            System.out.println("3. View Booking History");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.println();
                    System.out.println("Available Movies:");
                    for (String movie : movies.keySet()) {
                        System.out.println(movie + " - Seats: " + movies.get(movie));
                    }
                    System.out.println();
                    break;

                case 2:
                    System.out.print("Enter movie name to book: ");
                    String movieName = sc.nextLine();

                    if (movies.containsKey(movieName)) {
                        int seats = movies.get(movieName);
                        if (seats > 0) {
                            movies.put(movieName, seats - 1);
                            bookingHistory.add(movieName);
                            System.out.println("Ticket booked successfully for " + movieName + "!");
                        } else {
                            System.out.println("Sorry! No seats available for this movie.");
                        }
                    } else {
                        System.out.println("Movie not found. Please enter a correct movie name.");
                    }
                    break;

                case 3:
                    System.out.println();
                    System.out.println("Booking History:");
                    if (bookingHistory.isEmpty()) {
                        System.out.println("No tickets booked yet.");
                    } else {
                        for (String movie : bookingHistory) {
                            System.out.println(movie);
                        }
                    }
                    System.out.println();
                    break;

                case 4:
                    System.out.println("Thank you for using the system");
                    
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

}
