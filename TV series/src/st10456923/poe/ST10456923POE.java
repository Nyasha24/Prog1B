/*
 * Click nbfs://SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package st10456923.poe;
/**
 *
 * @author user
 */
public class ST10456923POE {

    public static void main(String[] args) {
        SeriesModel model = new SeriesModel("", "", "", "");
        
        // Display the menu
        System.out.println("LATEST SERIES - 2025");
        System.out.println("******************************");
        System.out.println("Enter (1) to launch menu or any other key to exit");
        
        // Use SeriesModel's scanner
        String choice = model.scanner.nextLine().trim();

        if (choice.equals("1")) {
            // Call the method to show the main menu
            showMenu(model);
        } else {
            System.out.println("Exiting application...");
        }
    }

    public static void showMenu(SeriesModel model) {
        int option;
        do {
            System.out.println("\nPlease select one of the following menu items:");
            System.out.println("1. Capture a new series");
            System.out.println("2. Search for a series");
            System.out.println("3. Update series age restriction");
            System.out.println("4. Delete a series");
            System.out.println("5. Print series report - 2025");
            System.out.println("6. Exit Application");
            System.out.print("Choose an option: ");

            option = model.scanner.nextInt();
            model.scanner.nextLine(); // Prints on new line

            switch (option) {
                case 1:
                    model.addSeries();
                    break;
                case 2:
                    model.SearchSeries();
                    break;
                case 3:
                    model.UpdateSeries();
                    break;
                case 4:
                   model.deleteSeries();
                    break;
                case 5:
                    model.printSeriesReport();
                    break;
                case 6:
                    System.out.println("Exiting application...");
                    break;
                default:
                    System.out.println("Invalid option. Try again!");
            }
        } while (option != 6);
    }
}
/*OpenAI (2025) ChatGPT [Large language model]. Available at: https://chat.openai.com/
 (Accessed: 4 September 2025).*/
