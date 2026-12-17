package Project.EmployeeManagementSystem;

import java.util.Scanner;

public class EmployeeManagementSystem {
    //CLASS EMPLOYEE
    static class employee{
        String name;
        long code;
        String designation;
        int exp;
        int age;
    }

    static int num;
    static int max = 20;

    //ARRAY OF EMPLOYEES TO STORE THE DATA IN THE FORM OF THE STRUCTURE OF THE ARRAY
    static employee emp[] = new employee[max];
    static employee tempemp[] = new employee[max];
    static employee sortemp[] = new employee[max];
    static employee sortemp1[] = new employee[max];
    static Scanner sc = new Scanner(System.in);

    //FUNCTION TO BUILD THE GIVEN DATATYPE
    static void build(){
        IO.println("Build the Table");
        IO.println("Maximum Entries can be " + max);

        IO.println("Enter the number of " + "Entries required");

        num = sc.nextInt();

        if(num > 20){
            IO.println("Maximum number of " + "Entries are 20");
            num = 20;
        }

        IO.println("Enter the following data:");

        for(int i = 0; i < num; i++){
            IO.println("Name ");
            emp[i].name = sc.next();

            IO.println("Employee ID ");
            emp[i].code = sc.nextLong();

            IO.println("Experience ");
            emp[i].designation = sc.next();

            System.out.print("Experience ");
            emp[i].exp = sc.nextInt();

            System.out.print("Age ");
            emp[i].age = sc.nextInt();
        }

        showMenu();
    }

    //FUNCTION TO INSERT THE DATA INTO GIVEN DATA TYPE
    static void insert(){
        if(num < max){
            int i = num;
            num++;

            System.out.print("Enter the information " + "of the Employee");
            System.out.print("Name ");
            emp[i].name = sc.next();

            System.out.print("Employee ID ");
            emp[i].code = sc.nextLong();

            System.out.print("Designation ");
            emp[i].designation = sc.next();

            System.out.print("Experience ");
            emp[i].exp = sc.nextInt();

            System.out.print("Age ");
            emp[i].age = sc.nextInt();
        }else{
            IO.println("Employee Table Full");
        }

        showMenu();
    }

    //FUNCTION THAT DELETE RECORD AT INDEX I
    static void deleteIndex(int i){
        for(int j = i; j < num - 1; j++){
            emp[j].name = emp[j + 1].name;
            emp[j].code = emp[j + 1].code;
            emp[j].designation = emp[j + 1].designation;
            emp[j].exp = emp[j + 1].exp;
            emp[j].age = emp[j + 1].age;
        }
            return;
    }

    //FUNCTION TO DELETE RECORD
    static void deleteRecord(){
        IO.println("Enter the Employee ID " + "to Delete Record");
        int code = sc.nextInt();

        for(int i = 0; i < num; i++){
            if(emp[i].code == code){
                deleteIndex(i);
                num--;
                break;
            }
        }
        showMenu();
    }

    static void searchRecord() {
        IO.println("Enter the Employee" + " ID to Search Record");
        int code = sc.nextInt();

        for (int i = 0; i < num; i++) {
            //IF THE DATA IS FOUND
            if (emp[i].code == code) {
                System.out.println("Name " + emp[i].name);
                System.out.println("Employee ID " + emp[i].code);
                System.out.println("Designation " + emp[i].designation);
                System.out.println("Experience " + emp[i].exp);
                System.out.println("Age " + emp[i].age);
                break;
            }
        }
            showMenu();
    }

    static void showMenu(){
        IO.println("-------------------------"
                + "Employee"
                + " Management System"
                + "-------------------------\n");

        System.out.println("Available Options:\n");
        System.out.print("Build Table         (1)\n");
        System.out.print("Insert New Entry    (2)\n");
        System.out.print("Delete Entry        (3)\n");
        System.out.print("Search a Record     (4)\n");
        System.out.print("Exit                (5)\n");

        int option = sc.nextInt();

        // Input Options
        // Call function on the basis of the
        // above option
        if (option == 1) {
            build();
        }
        else if (option == 2) {
            insert();
        }
        else if (option == 3) {
            deleteRecord();
        }
        else if (option == 4) {
            searchRecord();
        }
        else if (option == 5) {
            return;
        }
        else {
            System.out.println("Expected Options" + " are 1/2/3/4/5");
            showMenu();
        }
    }
    static void main() {
        showMenu();
    }
}
