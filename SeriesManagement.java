/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.seriesmangement;

import java.util.ArrayList;
import java.util.Scanner;

public class SeriesManagement{
    public ArrayList<SeriesModel> seriesList;
    private Scanner scanner;
    public Object seriesManagementList;

    public SeriesManagement() {
        seriesList = new ArrayList<>();
        scanner = new Scanner(System.in);
    }

    public void displayMenu() {
        System.out.println("LATEST SERIES - 2025");
        System.out.println("......");
        System.out.print("Enter (i) to launch menu or any other key to exit: ");
        String input = scanner.nextLine();
        
        if ("i".equalsIgnoreCase(input)) {
            showMainMenu();
        } else {
            exitSeriesApplication();
        }
    }

    private void showMainMenu() {
        while (true) {
            System.out.println("\nPlease select one of the following menu items:");
            System.out.println("(1) Capture a new series.");
            System.out.println("(2) Search for a series.");
            System.out.println("(3) Update series age restriction");
            System.out.println("(4) Delete a series.");
            System.out.println("(5) Print series report - 2025");
            System.out.println("(6) Exit Application.");
            
            String choice = scanner.nextLine();
            
            switch (choice) {
                case "1":
                    captureSeries();
                    break;
                case "2":
                    searchSeries();
                    break;
                case "3":
                    updateSeries();
                    break;
                case "4":
                    deleteSeries();
                    break;
                case "5":
                    seriesReport();
                    break;
                case "6":
                    exitSeriesApplication();
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    public void captureSeries() {
        System.out.println("\nCAPTURE A NEW SERIES");
        System.out.println("***********");
        
        System.out.print("Enter the series id: ");
        String id = scanner.nextLine();
        
        System.out.print("Enter the series name: ");
        String name = scanner.nextLine();
        
        String age = "";
        while (true) {
            System.out.print("Enter the series age restriction: ");
            age = scanner.nextLine();
            
            try {
                int ageValue = Integer.parseInt(age);
                if (ageValue >= 2 && ageValue <= 18) {
                    break;
                } else {
                    System.out.println("You have entered an incorrect series age!!!");
                    System.out.print("Please re-enter the series age >> ");
                }
            } catch (NumberFormatException e) {
                System.out.println("You have entered an incorrect series age!!!");
                System.out.print("Please re-enter the series age >> ");
            }
        }
        
        System.out.print("Enter the number of episodes for " + name + ": ");
        String episodes = scanner.nextLine();
        
        SeriesModel newSeries = new SeriesModel(id, name, age, episodes);
        seriesList.add(newSeries);
        
        System.out.println("Series processed successfully!!!");
        System.out.print("Enter (1) to launch menu or any other key to exit: ");
        String input = scanner.nextLine();
        
        if ("1".equals(input)) {
            showMainMenu();
        } else {
            exitSeriesApplication();
        }
    }

    public void searchSeries() {
        System.out.print("\nEnter the series id to search: ");
        String id = scanner.nextLine();
        
        boolean found = false;
        for (SeriesModel series : seriesList) {
            if (series.seriesId.equals(id)) {
                System.out.println("---");
                System.out.println("SERIES ID: " + series.seriesId);
                System.out.println("SERIES NAME: " + series.seriesName);
                System.out.println("SERIES AGE RESTRICTION: " + series.seriesAge);
                System.out.println("SERIES NUMBER OF EPISODES: " + series.seriesNumberOfEpisodes);
                System.out.println("---");
                found = true;
                break;
            }
        }
        
        if (!found) {
            System.out.println("---");
            System.out.println("Series with Series Id: " + id + " was not found!");
            System.out.println("---");
        }
        
        System.out.print("Enter (1) to launch menu or any other key to exit: ");
        String input = scanner.nextLine();
        
        if ("1".equals(input)) {
            showMainMenu();
        } else {
            exitSeriesApplication();
        }
    }

    public void updateSeries() {
        System.out.print("\nEnter the series id to update: ");
        String id = scanner.nextLine();
        
        boolean found = false;
        for (SeriesModel series : seriesList) {
            if (series.seriesId.equals(id)) {
                System.out.print("Enter the series name: ");
                series.seriesName = scanner.nextLine();
                
                String age = "";
                while (true) {
                    System.out.print("Enter the age restriction: ");
                    age = scanner.nextLine();
                    
                    try {
                        int ageValue = Integer.parseInt(age);
                        if (ageValue >= 2 && ageValue <= 18) {
                            series.seriesAge = age;
                            break;
                        } else {
                            System.out.println("You have entered an incorrect series age!!!");
                            System.out.print("Please re-enter the series age >> ");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("You have entered an incorrect series age!!!");
                        System.out.print("Please re-enter the series age >> ");
                    }
                }
                
                System.out.print("Enter the number of episodes: ");
                series.seriesNumberOfEpisodes = scanner.nextLine();
                
                System.out.println("Series updated successfully!");
                found = true;
                break;
            }
        }
        
        if (!found) {
            System.out.println("Series with Series Id: " + id + " was not found!");
        }
        
        System.out.print("Enter (1) to launch menu or any other key to exit: ");
        String input = scanner.nextLine();
        
        if ("1".equals(input)) {
            showMainMenu();
        } else {
            exitSeriesApplication();
        }
    }

    public void deleteSeries() {
        System.out.print("\nEnter the series id to delete: ");
        String id = scanner.nextLine();
        
        boolean found = false;
        for (int i = 0; i < seriesList.size(); i++) {
            if (seriesList.get(i).seriesId.equals(id)) {
                System.out.print("Are you sure you want to delete series " + id + " from the system? Yes (y) to delete: ");
                String confirm = scanner.nextLine();
                
                if ("y".equalsIgnoreCase(confirm)) {
                    seriesList.remove(i);
                    System.out.println("Series with Series Id: " + id + " was deleted!");
                } else {
                    System.out.println("Deletion cancelled.");
                }
                
                found = true;
                break;
            }
        }
        
        if (!found) {
            System.out.println("Series with Series Id: " + id + " was not found!");
        }
        
        System.out.print("Enter (1) to launch menu or any other key to exit: ");
        String input = scanner.nextLine();
        
        if ("1".equals(input)) {
            showMainMenu();
        } else {
            exitSeriesApplication();
        }
    }

    public void seriesReport() {
        System.out.println("\nSeries Report - 2025");
        
        if (seriesList.isEmpty()) {
            System.out.println("No series available.");
        } else {
            for (int i = 0; i < seriesList.size(); i++) {
                SeriesModel series = seriesList.get(i);
                System.out.println("Series " + (i + 1));
                System.out.println("---");
                System.out.println("SERIES ID: " + series.seriesId);
                System.out.println("SERIES NAME: " + series.seriesName);
                System.out.println("SERIES AGE RESTRICTION: " + series.seriesAge);
                System.out.println("NUMBER OF EPISODES: " + series.seriesNumberOfEpisodes);
                System.out.println("---");
            }
        }
        
        System.out.print("Enter (i) to launch menu or any other key to exit: ");
        String input = scanner.nextLine();
        
        if ("i".equalsIgnoreCase(input)) {
            showMainMenu();
        } else {
            exitSeriesApplication();
        }
    }

    public void exitSeriesApplication() {
        System.out.println("Exiting application...");
        scanner.close();
        System.exit(0);
    }
}
