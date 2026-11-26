package Project.CinemaTicketManager;

import java.util.Scanner;

public class TicketManager {
    static void main() {
        Scanner in = new Scanner(System.in);
        int value;
        int totalTickets = 0;
        double totalSales = 0.0;

        do {
            while(true){
                IO.println("===== CINEMA TICKET MANAGER =====");
                IO.println("1. Buy ticket");
                IO.println("2. Show ticket price");
                IO.println("3. Show total sales");
                IO.println("4. Exit");
                IO.println("Choose an option:");

                if(in.hasNextInt()){
                    value = in.nextInt();

                    if(value <= 0 || value > 4){
                        IO.println("Invalid input! Enter a value between 1 and 4");
                    }else{
                        break;
                    }
                }else{
                    IO.println("Invalid input");
                    in.next();
                }
            }

            switch (value){
                case 1:
                    double ticketPrice = 0.0;
                    IO.println("How old are you?");
                    int age;
                    while(true){
                        if(in.hasNextInt()){
                            age = in.nextInt();

                            if(age < 0 || age > 120){
                                IO.println("Invalid age");
                            }else{
                                break;
                            }
                        }else{
                            IO.println("Invalid input");
                            in.next();
                        }
                    }

                    if(age < 6){
                        ticketPrice = 0.0;
                        IO.println("The ticket is gratis!");
                    } else if (age <= 17) {
                        ticketPrice = 6.0;
                        IO.println("The price is €" + ticketPrice);
                    } else if (age <= 64) {
                        ticketPrice = 10.0;
                        IO.println("The price is €" + ticketPrice);
                    }else{
                        ticketPrice = 7.0;
                        IO.println("The price is €" + ticketPrice);
                    }
                    totalSales += ticketPrice;
                    totalTickets++;
                    break;

                case 2:
                    IO.println("PRICE LIST");
                    IO.println("Less than 6: Gratis");
                    IO.println("Between 6 and 17: €6");
                    IO.println("Between 18 and 64: €10");
                    IO.println("More than 64: €7");
                    IO.println();
                    break;

                case 3:
                    IO.println("Total tickets sold: " + totalTickets);
                    IO.println("Total Revenue: €" + String.format("%.2f", totalSales));
                    IO.println();
                    break;

                case 4:
                    IO.println("Exit...");
                    break;

                default:
                    IO.println("System error...");
                    break;
            }

        }while (value != 4);

    }
}
