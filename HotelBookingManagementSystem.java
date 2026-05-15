import java.util.Scanner;
public class HotelBookingManagementSystem {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
boolean[] rooms = new boolean[10];
int choice;
 do {
System.out.println("\n===== HOTEL BOOKING SYSTEM =====");
System.out.println("1. View Available Rooms");
System.out.println("2. Book a Room");
System.out.println("3. Cancel Booking");
System.out.println("4. Exit");
System.out.print("Enter your choice: ");
choice = sc.nextInt();
switch (choice) {
case 1:
System.out.println("\nRoom Status:");
for (int i = 0; i < rooms.length; i++) {
if (rooms[i] == false)
System.out.println("Room " + (i + 1) + " : Available");
 else
System.out.println("Room " + (i + 1) + " : Booked");
}
break;
case 2:
System.out.print("Enter room number to book (1-10): ");
int bookRoom = sc.nextInt();
if (bookRoom < 1 || bookRoom > 10) {
System.out.println("Invalid room number!");
} 
else if (rooms[bookRoom - 1]) {
System.out.println("Room already booked!");
} 
else {
rooms[bookRoom - 1] = true;
System.out.println("Room booked successfully!");
}
break;
case 3:
System.out.print("Enter room number to cancel (1-10): ");
int cancelRoom = sc.nextInt();
if (cancelRoom < 1 || cancelRoom > 10) {
System.out.println("Invalid room number!");
} 
else if (!rooms[cancelRoom - 1]) {
System.out.println("Room is not booked!");
} 
else {
rooms[cancelRoom - 1] = false;
System.out.println("Booking cancelled successfully!");
}
break;
case 4:
System.out.println("Thank you for using the system!");
break;
default:
System.out.println("Invalid choice! Try again.");
}
} 
while (choice != 4);
sc.close();
}
}