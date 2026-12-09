package Project.MediaManagement;

import java.util.Scanner;

public class Main {
    static void main(String[] args){
        Scanner in = new Scanner(System.in);
        Store store = new Store();
        int value = -1;

        do{
            IO.println("\n===== MEDIA STORE =====");
            IO.println("1. Add Media");
            IO.println("2. Remove Media");
            IO.println("3. Print all media");
            IO.println("4. Find media by Id");
            IO.println("5. Find media by Artist");
            IO.println("6. Find media by Title");
            IO.println("7. Print all media by gener");

            if(!in.hasNextInt()){
                IO.println("Incorrect input");
                in.nextLine();
                continue;
            }

        }while (value != 0);


    }
}
