package main;

import config.config;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        config db = new config();

        while (true) {
            System.out.println("\n=== Car Rental System ===");
            System.out.println("1. Add Car");
            System.out.println("2. View Cars");
            System.out.println("3. Update Cars");
            System.out.println("4. Delete Car");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {
                case 1: // Add Car
                    System.out.print("Enter CarID: ");
                    String carId = sc.nextLine();
                    System.out.print("Enter Model: ");
                    String model = sc.nextLine();
                    System.out.print("Enter PlateNo: ");
                    String plateNo = sc.nextLine();
                    System.out.print("Enter Status: ");
                    String status = sc.nextLine();

                    String sqlCar = "INSERT INTO tble_cars (CarID, Model, PlateNo, Status) VALUES (?,?,?,?)";
                    db.addRecord(sqlCar, carId, model, plateNo, status);
                    break;
                    
                    
                case 2:
                    String carsQuery = "SELECT *FROM tble_cars";
                    String [] carsHeaders = {"CarID", "Model", "PlateNo", "Status"};
                    String [] carsColumns = {"CarID", "Model", "PlateNo", "Status"};
                    db.viewRecords(carsQuery, carsHeaders, carsColumns);
                    
                    break;
                    
                case 3:
                    System.out.print ("Enter CarID to Update: ");
                    String updateId = sc.nextLine();
                    System.out.print ("Enter New Model: ");
                    String updateModel = sc.nextLine();
                    System.out.print ("Enter PlateNo: ");
                    String updatenewPlate = sc.nextLine();
                    System.out.print ("Enter New Status: ");
                    String updateStatus = sc.nextLine();
                    
                    String sqlUpdate = "UPDATE tble_cars SET Model=?, PlateNo=?, Status=? WHERE CarID=?";
                    db.updateRecord(sqlUpdate, updateModel, updatenewPlate, updateStatus, updateId);
                    break;
                    
                case 4:
                    System.out.print("Enter CarID to Delete: ");
                    String deleteId = sc.nextLine();
                    
                    
                    String sqlDelete = "DELETE FROM tble_cars WHERE CarID = ?";
                    db.deleteRecord(sqlDelete, deleteId);
                    break;
                    
                    
                    
                    
             
            }
        }
    }
    
    
}
