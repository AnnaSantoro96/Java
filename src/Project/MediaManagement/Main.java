package Project.MediaManagement;

import Project.Store.Type;

import java.util.Scanner;

public class Main {
    static void main(String[] args) throws NoMediaAvailabelException {
        Scanner in = new Scanner(System.in);
        Type type = null;
        Store store = new Store();

        IO.println("Enter type");
        String chooseType = in.nextLine();
        type = Type.valueOf(chooseType.toUpperCase().trim());

        if(type == Type.CD){
            IO.println("You choose a CD");
            IO.println("Enter id");
            String id = in.nextLine();

            IO.println("Enter the artist");
            String artist = in.nextLine();

            IO.println("Enter genre");
            String genre = in.nextLine();

            IO.println("Enter year");
            String year = in.nextLine();

            store.addMedia(new CD(id, type, artist, genre, year));
        }else {
            IO.println("You choose Vinyl");
            IO.println("You choose a CD");
            IO.println("Enter id");
            String id = in.nextLine();

            IO.println("Enter the artist");
            String artist = in.nextLine();

            IO.println("Enter genre");
            String genre = in.nextLine();

            IO.println("Enter year");
            String year = in.nextLine();

            IO.println("Enter rpm");
            String rpm = in.nextLine();

            store.addMedia(new Vinyl(id, type, artist, genre, year, rpm));
        }
            store.printAll();
    }
}
