/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prog_ass1_2025;

/**
 *
 * @author arain
 */
import java.util.Scanner;
public class Menu {
    
    private static Scanner input = new Scanner(System.in);
    private static boolean systemRun = true;
    
    public static void setSystemRun(boolean value) 
    {
        systemRun = value;
    }
    
    public static void displayMenu()
    {
        System.out.println("Latest series - 2025");
        System.out.println("*********************");
        System.out.println("Enter (1) to launch menu or any other key to exit: ");
        
        String choice = input.nextLine();
        
        if (choice.equals("1")) 
        {
            System.out.println("Launching.....");
            launchMainMenu();
        }else{
            System.out.println("Exiting...");
            systemRun = false;
        }
    }
    
    public static void launchMainMenu()
    {
        
        while(systemRun)
        {
            System.out.println("Please select one of the following menu items: ");
            System.out.println("(1) Capture a new serires");
            System.out.println("(2) Search for a series");
            System.out.println("(3) Update series");
            System.out.println("(4) Delete a series");
            System.out.println("(5) Print series report - 2025");
            System.out.println("(6) Exit application");
            
            String choice = input.nextLine();
            
            switch (choice)
            {
                case "1":
                    System.out.println("Capture ne series");
                    Series.captureSeries();
                    break;
                case "2":
                    System.out.println("2");
                    Series.searchSeries();
                    break;
                case "3":
                    System.out.println("3");
                    Series.updateSeries();
                    break;
                case "4":
                    System.out.println("4");
                    Series.deleteSeries();
                    break; 
                case "5":
                    System.out.println("5");
                    Series.seriesReport();
                    break;
                case "6":
                    System.out.println("6");
                    Series.exitSeriesApplication();
                    break;  
                default: 
                    System.out.println("Invalid choice. Please try gain");
            }
        }
    }
    
        
}
