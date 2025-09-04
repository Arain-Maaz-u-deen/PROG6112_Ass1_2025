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
import java.util.ArrayList;

public class Series {
    
    private static ArrayList<Series> seriesList = new ArrayList<>();
    
    private String seriesID;
    private String name;
    private int ageRestriction;
    private int episodeNum;
    
    public Series(String seriesID, String name, int ageRestriction, int episodesNum)
    {
        this.seriesID = seriesID;
        this.name = name;
        this.ageRestriction = ageRestriction;
        this.episodeNum = episodesNum;
    }
    
    public void setSeriesID(String seriesID)
    {
        this.seriesID = seriesID;
    }
    public void setName(String name)
    {
        this.name = name;
    }
    public void setAgeRestriction(int ageRestriction)
    {
        this.ageRestriction = ageRestriction;
    }
    public void setEpisodeNum(int episodeNum)
    {
        this.episodeNum = episodeNum;
    }
    
    public String getSeriesID()
    {
        return seriesID;
    }
    public String getName()
    {
        return name;
    }
    public int getAgeRestriction()
    {
        return ageRestriction;
    }
    public int getEpisodeNum()
    {
        return episodeNum;
    }
    
    /////change naem
    public static void captureSeries()
    {
        Scanner input = new Scanner(System.in);
        
        System.out.println("Capture a new series \n***********************");
        
        System.out.println("Enter the series id: ");
        String seriesID = input.nextLine();
        System.out.println("Enter the series name: ");
        String name = input.nextLine();
        
        int age = 0;
        boolean validAge = false;
        
        while(!validAge)
        {
            System.out.println("Enter the age restriction: ");
            
            if (input.hasNextInt())
            {
                age = input.nextInt();
                input.nextLine();
                
                if (age>=2 && age <=18)
                {
                    validAge = true;
                }else{
                    System.out.println("Invalid age restriction.\nAge must be between '2' and '18'.");
                    input.nextLine();
                    //check if really needed
                }
            }
        }
        
        int episodes = 0;
        boolean validEpisodes = false;
        
        while(!validEpisodes)
        {
            System.out.println("Enter number of episodes for "+name + ": ");
            
            if (input.hasNextLine())
            {
                episodes = input.nextInt();
                input.nextLine();
                
                if (episodes > 0)
                {
                    validEpisodes = true;
                }else{
                    System.out.println("Invalid number of episodes. Please try again");
                    input.nextLine();
                }
            }
        }
        
        Series newSeries = new Series(seriesID, name, age, episodes);
        seriesList.add(newSeries);
        
        System.out.println("Series successfully captued");
        
    }
    
    public static void searchSeries()
    {
        Scanner input = new Scanner(System.in);
        System.out.println("Search for series\n***************");
        System.out.println("Enter the series ID to search: ");
        String searchID = input.nextLine();
        
        Series findSeries = null;
        for (int i = 0; i < seriesList.size(); i++) 
        {
            if (seriesList.get(i).getSeriesID().equals(searchID))
            {
                findSeries = seriesList.get(i);
                break;
            }
        }
        
        if (findSeries != null)
        {
            System.out.println("Series found: ");
            System.out.println("SERIES ID: "+findSeries.getSeriesID());
            System.out.println("SERIES NAME: "+findSeries.getName());
            System.out.println("AGE RESTRICTION: "+findSeries.ageRestriction);
            System.out.println("Number of episodes: "+findSeries.episodeNum);
        }else{
            System.out.println("Series "+searchID+" not found");
        }
        
    }
    
    public static void updateSeries()
    {
        Scanner input = new Scanner(System.in);
        System.out.println("Update series\n**********");
        System.out.println("Enter the series ID to update: ");
        String updateID = input.nextLine();
        
        Series findSeries = null;
        for (int i = 0; i < seriesList.size(); i++) 
        {
            if (seriesList.get(i).getSeriesID().equals(updateID)) 
            {
                findSeries = seriesList.get(i);
                break;
            }
        }
        
        if (findSeries!= null) 
        {
            System.out.println("Series found: ");
            System.out.println("SERIES ID: "+findSeries.getSeriesID());
            System.out.println("SERIES NAME: "+findSeries.getName());
            System.out.println("AGE RESTRICTION: "+findSeries.ageRestriction);
            System.out.println("Number of episodes: "+findSeries.episodeNum);
            
            System.out.println("Enter a new name? (press enter to keepname)");
            String newName = input.nextLine();
            if (!newName.isEmpty())
            {
                findSeries.setName(newName);
            }
            
            int newAge = findSeries.getAgeRestriction();
            //boolean validAge = false;
            
            System.out.println("Enter new age restriction. (press enter to keep same)");
            String ageInput = input.nextLine();
            
            if (!ageInput.isEmpty())
            {
                newAge = input.nextInt();
                input.nextLine();
                
                if (newAge >=2 && newAge <=18)
                {
                    findSeries.setAgeRestriction(newAge);
                    //validAge = true;
                }else{
                    System.out.println("Invalid age restriction (keeping current age)");
                }
            }
            
            int newEpisodes = findSeries.getEpisodeNum();
            System.out.println("Enter new number of episodes.(press enter to keep current)");
        
            String episodesInput = input.nextLine();
            if (!episodesInput.isEmpty())
            {
                newEpisodes = input.nextInt();
                input.nextLine();
                
                if (newEpisodes>0)
                {
                    findSeries.setEpisodeNum(newEpisodes);
                }else{
                    System.out.println("Invalid number of episodes(keeping current number)");
                }
            }
            
            System.out.println("Series updated successfully");
        }else{
            System.out.println("Series "+updateID+" not found");
        }       
    }
    
    public static void deleteSeries()
    {
        Scanner input = new Scanner(System.in);
        System.out.println("Delete series\n*************");
        System.out.println("Enter the series ID to delete: ");
        String deleteID = input.nextLine();
        
        Series findSeries = null;
        for (int i = 0; i < seriesList.size(); i++) 
        {
            if (seriesList.get(i).getSeriesID().equals(deleteID)) 
            {
                findSeries = seriesList.get(i);
                break;
            }
        }
        
        if (findSeries != null) 
        {
            System.out.println("Series found:");
            System.out.println("SERIES ID: " + findSeries.getSeriesID());
            System.out.println("SERIES NAME: " + findSeries.getName());
            System.out.println("AGE RESTRICTION: " + findSeries.getAgeRestriction());
            System.out.println("Number of episodes: " + findSeries.getEpisodeNum());
            System.out.print("Are you sure you want to delete this series? (yes/no): ");
            String confirmation = input.nextLine().trim().toLowerCase();

            if (confirmation.equals("yes")) 
            {
                seriesList.remove(findSeries);
                System.out.println("Series deleted successfully.");
            } else {
                System.out.println("Deletion cancelled.");
            }
            
        } else {
            System.out.println("Series " + deleteID + " not found");
        }
        
    }
    
    public static void seriesReport()
    {
        System.out.println("Series report\n**********");
        
        if (!seriesList.isEmpty())
        {
            for (int i = 0; i < seriesList.size(); i++) 
            {
                Series s = seriesList.get(i);
                System.out.println("Series" + (i + 1) + ":");
                System.out.println("Series ID: " + s.getSeriesID());
                System.out.println("Name: " + s.getName());
                System.out.println("Age Restriction: " + s.getAgeRestriction());
                System.out.println("Number of episodes: " + s.getEpisodeNum());
            }
        }else{
            System.out.println("No series available");
        }
    }
    
    
    // method for unit tests only
    public static void exitSeriesApplication()
    {
        System.out.println("Thank you. Goodbye!");
        Menu.setSystemRun(false);
    }
    
    public static ArrayList<Series> getSeriesList()
    {
        return seriesList;
    }
        
    public static void clearSeriesList() 
    {
        seriesList.clear();
    }
        
}
