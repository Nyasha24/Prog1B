/*
 * Click nbfs://SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package st10456923.poe;
import java.util.ArrayList; 
import java.util.Scanner;
/**
 *
 * @author user
 */
public class SeriesModel {
   public Scanner scanner = new Scanner(System.in);
    public ArrayList<SeriesModel> seriesList = new ArrayList<>(); 
    public String SeriesId; 
    public String SeriesName;
    public String SeriesAge;
    public String SeriesNumberOfEpisodes;
    
    // Constructor
    public SeriesModel(String seriesId, String seriesName, String seriesAge, String seriesNumberOfEpisodes) {
        this.SeriesId = seriesId;
        this.SeriesName = seriesName;
        this.SeriesAge = seriesAge;
        this.SeriesNumberOfEpisodes = seriesNumberOfEpisodes;
    }
    
    public void addSeries() {       // Method to add a series
        System.out.print("Enter the series Id: "); 
        Scanner scanner = new Scanner(System.in);
        String seriesId = scanner.nextLine().trim(); 
        System.out.print("Enter the series Name: "); 
        String seriesName = scanner.nextLine().trim(); 
        
        // Ensure age restriction is between 2 and 18
        String seriesAge;
        while (true) {
            System.out.print("Enter the series age restriction (2-18): ");
            seriesAge = scanner.nextLine().trim();
            int age = Integer.parseInt(seriesAge);  
            if (age >= 2 && age <= 18) {
                break;
            }
            System.out.println("Error: Age restriction must be between 2 and 18.");
        }
        
        System.out.print("Enter the number of episodes for " + seriesName + ": "); 
        String seriesNumberOfEpisodes = scanner.nextLine().trim(); 
        
        // Add to seriesList
        seriesList.add(new SeriesModel(seriesId, seriesName, seriesAge, seriesNumberOfEpisodes));
        
        // Print details
        System.out.println("\nSeries Details:");
        System.out.println("******************************");
        System.out.println("Series ID: " + seriesId);
        System.out.println("Series Name: " + seriesName);
        System.out.println("Age Restriction: " + seriesAge);
        System.out.println("Number of Episodes: " + seriesNumberOfEpisodes);
        System.out.println("Series details have been successfully saved");
    }
    
    public void SearchSeries() {    // Method to search for a series by SeriesId  assisted by Open AI ChatGpt
        System.out.print("Enter the Series ID to search: ");
        String searchId = scanner.nextLine().trim();
        
        int index = 0;
        while (index < seriesList.size()) {
            SeriesModel series = seriesList.get(index);
            if (series.SeriesId.equalsIgnoreCase(searchId)) {
                System.out.println("\nSeries Found:");
                System.out.println("******************************");
                System.out.println("Series ID: " + series.SeriesId);
                System.out.println("Series Name: " + series.SeriesName);
                System.out.println("Age Restriction: " + series.SeriesAge);
                System.out.println("Number of Episodes: " + series.SeriesNumberOfEpisodes);
                return;
            }
            index++;
        }
        System.out.println("Error: No series found with ID " + searchId);
    }
    public void UpdateSeries ()
    { // Method to update series details 
       System.out.print("Enter the Series ID to update: ");
        String searchId = scanner.nextLine().trim();
        
        int index = 0;
        while (index < seriesList.size()) {
            SeriesModel series = seriesList.get(index);
            if (series.SeriesId.equalsIgnoreCase(searchId)) {
                System.out.println("\nSeries Found: " + series.SeriesName);
                System.out.println("Current Details:");
                System.out.println("******************************");
                System.out.println("Series ID: " + series.SeriesId);
                System.out.println("Series Name: " + series.SeriesName);
                System.out.println("Age Restriction: " + series.SeriesAge);
                System.out.println("Number of Episodes: " + series.SeriesNumberOfEpisodes);
                
                // Update SeriesId
                System.out.print("Enter new Series ID: ");
                String newSeriesId = scanner.nextLine().trim();
                
                // Update SeriesName
                System.out.print("Enter new Series Name: ");
                String newSeriesName = scanner.nextLine().trim();
                
                // Update SeriesAge 
                String newSeriesAge;
                while (true) {
                    System.out.print("Enter new series age restriction (2-18): ");
                    newSeriesAge = scanner.nextLine().trim();
                    int age = Integer.parseInt(newSeriesAge); // Assumes numeric input
                    if (age >= 2 && age <= 18) {
                        break;
                    }
                    System.out.println("Error: Age restriction must be between 2 and 18.");
                }
                
                // Update SeriesNumberOfEpisodes
                System.out.print("Enter new number of episodes for " + newSeriesName + ": ");
                String newSeriesNumberOfEpisodes = scanner.nextLine().trim();
                
                // Update the series
                series.SeriesId = newSeriesId;
                series.SeriesName = newSeriesName;
                series.SeriesAge = newSeriesAge;
                series.SeriesNumberOfEpisodes = newSeriesNumberOfEpisodes;
                
                // Print updated details
                System.out.println("\nUpdated Series Details:");
                System.out.println("******************************");
                System.out.println("Series ID: " + series.SeriesId);
                System.out.println("Series Name: " + series.SeriesName);
                System.out.println("Age Restriction: " + series.SeriesAge);
                System.out.println("Number of Episodes: " + series.SeriesNumberOfEpisodes);
                System.out.println("Series details have been successfully updated");
                return;
            }
            index++;
        }
        System.out.println("Error: No series found with ID " + searchId);
    }
    public void deleteSeries()
    {
        // Method to delete a series
        System.out.print("Enter the Series ID to delete: ");
        String searchId = scanner.nextLine().trim();
        
        int index = 0;
        while (index < seriesList.size()) {
            SeriesModel series = seriesList.get(index);
            if (series.SeriesId.equalsIgnoreCase(searchId)) {
                seriesList.remove(index);
                System.out.println("\nSeries with ID " + searchId + " deleted successfully");
                return;
            }
            index++;
        }
        System.out.println("Error: No series found with ID " + searchId);
    }
    public void printSeriesReport()
    {   // Method to print the series report 
         if (seriesList.isEmpty()) {
            System.out.println("\nNo series available in the report.");
            return;
        }
        
        System.out.println("\nSeries Report - 2025");
        System.out.println("******************************");
        int index = 0;
        while (index < seriesList.size()) {
            SeriesModel series = seriesList.get(index);
            System.out.println("\nSeries " + (index + 1) + ":");
            System.out.println("Series ID: " + series.SeriesId);
            System.out.println("Series Name: " + series.SeriesName);
            System.out.println("Age Restriction: " + series.SeriesAge);
            System.out.println("Number of Episodes: " + series.SeriesNumberOfEpisodes);
            index++;
        }
        System.out.println("\nEnd of Report");
    }
}