package com.MovieTicket;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		BookingService service = new BookingService();

		int choice;

		do {

			System.out.println("=========================================");
			System.out.println("       MOVIE TICKET SYSTEM");
			System.out.println("=========================================");

			System.out.println("1. View Available Seats");
			System.out.println("2. Book Ticket");
			System.out.println("3. Cancel Ticket");
			System.out.println("4. View Booked Seats");
			System.out.println("5. View Waiting List");
			System.out.println("6. Exit");

			System.out.println("=========================================");
			System.out.print("Enter Your Choice: ");

			choice = sc.nextInt();

			switch (choice) {

			case 1:
				service.displayBookedSeats();
				break;

			case 2:

				System.out.print("Enter Customer ID: ");
				int cId = sc.nextInt();

				System.out.print("Enter Customer Name: ");
				String cName = sc.next();

				System.out.print("Enter Seat Number: ");
				int seatno = sc.nextInt();

				Customer cmr = new Customer(cId, cName, seatno);

				service.bookTicket(cmr);

				break;

			case 3:

				System.out.print("Enter Seat Number to Cancel: ");
				int cancelSeat = sc.nextInt();

				service.cancelTicket(cancelSeat);

				break;

			case 4:
				service.displayBookedSeats();
				break;

			case 5:
				service.displayWaitingList();
				break;

			case 6:
				System.out.println("Thank you for using Movie Ticket System!");
				break;

			default:
				System.out.println("Invalid Choice! Try Again.");
			}

		} while (choice != 6);

		sc.close();
	}
}