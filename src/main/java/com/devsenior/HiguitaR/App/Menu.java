package com.devsenior.HiguitaR.App;


import com.devsenior.HiguitaR.Exceptions.SatelliteNoExist;
import com.devsenior.HiguitaR.Model.Status;
import com.devsenior.HiguitaR.Service.SatelliteService;
import java.util.Scanner;

public class Menu {
    Scanner sc = new Scanner(System.in);
    String option;
    SatelliteService satellite = new SatelliteService();

    public void startMenu(){
        System.out.println("**************** MENU ********************");
        System.out.println("1. Add Satellite");
        System.out.println("2. Add Satellite Measurement");
        System.out.println("3. Change Satellite Status (active, inactive, maintenance)");
        System.out.println("4. Check Satellite Status");
        System.out.println("5. Consult Satellite Measurement History");
        System.out.println("0. Exit");
        System.out.println("******************************************");

    }

    public void Start(){
        startMenu();
        option = sc.next();
        sc.nextLine();
        label:
        while (option != "0"){
            switch (option) {
                case "1":
                    addSatellite();
                    break;
                case "2":
                    addMeasure();
                    break;
                case "3":
                    statusChange();
                    break;
                case "4":
                    checkStatus();
                    break;
                case "5":
                    measureHistory();
                    break;
                case "0":
                    System.out.println("Closing the app!.......");
                    sc.close();
                    break label;
                default:
                    System.out.println("Enter a valid Option!");
                    break;
            }
            System.out.println("Enter other option!");
            option = sc.next();
            sc.nextLine();
        }

    }

    private void addSatellite(){
        System.out.println("Enter Satellite ID: ");
        String id = sc.next();
        sc.nextLine();
        if (satellite.addSatellite(id, Status.ACTIVE)){
            System.out.println("Add Satellite Successful!");
        }else{
            System.out.println("Something went wrong!");
        }
    }

    private void addMeasure(){
        try {
            System.out.println("Enter Satellite ID: ");
            String id = sc.next();
            sc.nextLine();
            System.out.println("Enter Satellite Measure");
            double measure = sc.nextDouble();
            sc.nextLine();
            if (measure > 0.0){
                if (satellite.addMeasure(id, measure)){
                    System.out.println("Add Measure Successful!");
                }else {
                    System.out.println("Something went wrong!");
                }

            }else{
                System.out.println("Enter a Valid Measure!");
            }
        }catch (SatelliteNoExist e){
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    private void statusChange(){
        try {
            System.out.println("Enter Satellite ID: ");
            String id = sc.next();
            sc.nextLine();
            System.out.println("Enter Satellite New Status!");
            String status = sc.next();
            switch (status.toLowerCase()) {
                case "active":
                    if (satellite.statusChange(id, Status.ACTIVE)) {
                        System.out.println("Change status successful!");
                    } else {
                        System.out.println("Something went wrong!");
                    }
                    break;
                case "inactive":
                    if (satellite.statusChange(id, Status.INACTIVE)) {
                        System.out.println("Change status successful!");
                    } else {
                        System.out.println("Something went wrong!");
                    }
                    break;
                case "maintenance":
                    if (satellite.statusChange(id, Status.MAINTENANCE)) {
                        System.out.println("Change status successful!");
                    } else {
                        System.out.println("Something went wrong!");
                    }
                    break;
                default:
                    System.out.println("Enter a valid option!");
                    break;
            }
        }catch (SatelliteNoExist e){
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    private void checkStatus(){
        try {
            System.out.println("Enter Satellite ID: ");
            String id = sc.next();
            sc.nextLine();
            System.out.println("satellite status number: " + " " +
                    satellite.satelliteStatus(id));
        }catch (SatelliteNoExist e){
            System.out.println("ERROR: " + e.getMessage());
        }

    }

    private void measureHistory(){
        try{
            System.out.println("Enter Satellite ID: ");
            String id = sc.next();
            sc.nextLine();
            System.out.println("satellite Measurements: " + " " +
                    satellite.satelliteHistory(id));
        }catch (SatelliteNoExist e){
            System.out.println("ERROR: " + e.getMessage());
        }
    }
}
