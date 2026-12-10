package Project.MediaManagement;

import Project.MediaManagement.Enum.Type;
import Project.MediaManagement.Exception.MediaAlreadyExsistsException;
import Project.MediaManagement.Exception.NoMediaAvailabelException;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static String readNoBlankString(Scanner in, String message, String errorMessage){
        IO.println(message);
        String value = in.nextLine();

        while (value.isBlank()){
            IO.println(errorMessage);
            IO.println(message);
            value = in.nextLine();
        }
        return value.trim();
    }

    private static Type readType(Scanner in, String message, String errorMessage){
        IO.println(message);
        String type = in.nextLine();
        Type typeValue = Type.valueOf(type);

        while (type.isBlank()){
            IO.println(errorMessage);
            IO.println(message);
            type = in.nextLine();
            typeValue = Type.valueOf(type);
        }
        return typeValue;
    }

    private static int readInt(Scanner in, String message, String errorMessage, int min, int max){
        while (true){
            IO.println(message);

            if(!in.hasNextInt()){
                IO.println(errorMessage);
                in.nextLine();
                continue;
            }

            int value = in.nextInt();
            in.nextLine();

            if(value < min || value > max){
                IO.println(errorMessage);
                continue;
            }
            return value;
        }
    }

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
            IO.println("0. Exit");

          value = readInt(in, "Choose an option", "Invalid value", 0, 7);

          if(value == 0){
              IO.println("BYE BYE...");
              break;
          }

          switch (value){
              case 1:
                  IO.println("Add a media");
                  Type type = readType(in, "Enter the type", "Invalid type");

                  if(type == Type.CD){
                      String id = readNoBlankString(in, "Enter id", "Invalid id");
                      String artist = readNoBlankString(in, "Enter the artist", "Invalid artist");
                      String title = readNoBlankString(in, "Enter the title", "Invalid title");
                      String gener = readNoBlankString(in, "Enter the gener", "Invalid gener");
                      String year = readNoBlankString(in, "Enter the year", "Invalid year");
                      Type type1 = readType(in, "Enter type", "Invalid type");

                      try {
                          store.addMedia(new CD(id, artist, title, gener, year, type1));
                          IO.println("CD added successfully!");
                      }catch (MediaAlreadyExsistsException e){
                          IO.println("ERROR: " + e.getMessage());
                      }
                  }else {
                      String idVinyl = readNoBlankString(in, "Enter the id", "Invalid id");
                      String artistVinyl = readNoBlankString(in, "Enter the artist", "Invalid artist");
                      String titleVinyl = readNoBlankString(in, "Enter the title", "Invalid title");
                      String generVinyl = readNoBlankString(in, "Enter the gener", "Invalid gener");
                      String yearVinyl = readNoBlankString(in, "Enter the year", "Invalid year");
                      Type typeVinyl = readType(in, "Enter the type", "Invalid type");
                      String rpm = readNoBlankString(in, "Enter the rpm", "Invalid rpm");

                      try {
                          store.addMedia(new Vinyl(idVinyl, artistVinyl, titleVinyl, generVinyl, yearVinyl, typeVinyl, rpm));
                          IO.println("Vinyl added successfully!");
                      }catch (MediaAlreadyExsistsException e){
                          IO.println("ERROR: " + e.getMessage());
                      }
                  }
                  break;

              case 2:
                  String id = readNoBlankString(in, "Enter the id to remove", "Invalid id");
                  try {
                      store.removeMedia(id);
                      IO.println("Media removed successfully!");
                  } catch (NoMediaAvailabelException e) {
                      IO.println("ERROR: " + e.getMessage());
                  }
                  break;

              case 3:
                  IO.println("Total Media");
                  try {
                      store.printAll();
                  } catch (NoMediaAvailabelException e) {
                      IO.println("ERROR: " + e.getMessage());
                  }
                  break;

              case 4:
                  String id1 = readNoBlankString(in, "Enter the id", "Invalid id");
                  try {
                      ArrayList<Media> mediaById = store.findAllMediaById(id1);
                      IO.println(mediaById);
                  }catch (IllegalArgumentException e){
                      IO.println("ERROR: " + e.getMessage());
                  }
                  break;

              case 5:
                  String artist1 = readNoBlankString(in, "Enter the artist", "Invalid artist");
                  try {
                      ArrayList<Media> mediaByArtist = store.findAllMediaByArtist(artist1);
                      IO.println(mediaByArtist);
                  }catch (IllegalArgumentException e){
                      IO.println("ERROR: " + e.getMessage());
                  }
                  break;

              case 6:
                  String title1 = readNoBlankString(in, "Enter the title", "Invalid title");
                  try {
                      ArrayList<Media> mediaByTitle = store.findAllMediaByTitle(title1);
                      IO.println(mediaByTitle);
                  }catch (IllegalArgumentException e){
                      IO.println("ERROR: " + e.getMessage());
                  }
                  break;

              case 7:
                  String gener1 = readNoBlankString(in, "Enter the gener", "Invalid gener");
                  IO.println("All " + gener1 + " media");
                  try {
                      store.printAllMediaByGener(gener1);
                  }catch (IllegalArgumentException e){
                      IO.println("ERROR: " + e.getMessage());
                  }
                  break;

              default:
                  IO.println("SYSTEM ERROR...");
          }

        }while (value != 0);

    }
}
