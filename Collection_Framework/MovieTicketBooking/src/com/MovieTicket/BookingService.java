package com.MovieTicket;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Set;

public class BookingService {

	List<Customer> list = new ArrayList<Customer>();

	Set<Integer> set = new HashSet<Integer>();

	Queue<Customer> que = new LinkedList<Customer>();

	public void bookTicket(Customer customer) {

		int seatno = customer.getSeatNumber();

		if (seatno < 1 || seatno > 10) {
			System.out.println("Invalid Seat number ");
		}
		if (!set.contains(seatno)) {
			list.add(customer);
			set.add(seatno);

			System.err.println("Ticket booking Succesfully...!");
		} else {
			que.add(customer);

			System.out.println("Seat already booked..!");

			System.out.println("Added to waiting list..!");
		}

	}

	public void displayAvailableSeats() {

		System.out.println("========== AVAILABLE SEATS ==========");

		for (int i = 1; i <= 10; i++) {

			if (!set.contains(i)) {

				System.out.println("Seat " + i + " is Available");

			}
		}
	}

	public void displayBookedSeats() {
//		System.out.println("Booked Seats ...!");

		for (Integer seat : set) {
			System.out.println("Seat no:" + seat);
		}
	}

	public void displayWaitingList() {

		System.out.println("Waiting List:");

		if (que.isEmpty()) {
			System.out.println("No customers in waiting list.");
			return;
		}

		for (Customer customer : que) {
			System.out.println(customer);
		}
	}

	public void cancelTicket(int seatNumber) {

		if (!set.contains(seatNumber)) {
			System.out.println("This seat is not booked.");
			return;
		}

		Customer cancelledCustomer = null;

		for (Customer customer : list) {

			if (customer.getSeatNumber() == seatNumber) {
				cancelledCustomer = customer;
				break;
			}
		}

		list.remove(cancelledCustomer);

		if (!que.isEmpty()) {

			Customer nextCustomer = que.poll();

			nextCustomer.setSeatNumber(seatNumber);

			list.add(nextCustomer);

			System.out.println("Seat " + seatNumber + " assigned to " + nextCustomer.getcName());

		} else {

			set.remove(seatNumber);

			System.out.println("Seat " + seatNumber + " is now available.");
		}
	}

}
