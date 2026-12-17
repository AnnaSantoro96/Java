package Project.MediaManagement.UI;

import Project.MediaManagement.Enum.Type;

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


    }
}
