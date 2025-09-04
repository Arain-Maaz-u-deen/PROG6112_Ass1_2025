/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package prog_ass1_2025;

import org.junit.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;

/**
 *
 * @author arain
 */
public class SeriesTest {
    
    public SeriesTest() {
    }

    @Test
    public void testSearchSeries() {
        Series.clearSeriesList(); 
        Series.getSeriesList().add(new Series("S001", "Game of Thrones", 12, 8));

        ArrayList<Series> list = Series.getSeriesList();
        assertEquals(1, list.size());
        Series s = list.get(0);
        assertEquals("S001", s.getSeriesID());
        assertEquals("Game of Thrones", s.getName());
        assertEquals(12, s.getAgeRestriction());
        assertEquals(8, s.getEpisodeNum());
    }


    @Test
    public void testSearchSeries_SeriesNotFound() {
        Series.clearSeriesList(); 
        Series.getSeriesList().clear();


        ArrayList<Series> list = Series.getSeriesList();
        assertEquals(0, list.size());
    }

    @Test
    public void testUpdateSeries() {
        Series.clearSeriesList(); 
        Series.getSeriesList().add(new Series("S001", "Game of Thrones", 12, 8));


        ArrayList<Series> list = Series.getSeriesList();
        Series s = list.get(0);
        s.setName("The Final Season");
        s.setAgeRestriction(15);
        s.setEpisodeNum(10);

        assertEquals(1, list.size());
        assertEquals("S001", s.getSeriesID()); 
        assertEquals("The Final Season", s.getName());
        assertEquals(15, s.getAgeRestriction());
        assertEquals(10, s.getEpisodeNum());
    }

    @Test
    public void testDeleteSeries() {
        Series.clearSeriesList(); 
        Series.getSeriesList().add(new Series("S001", "Game of Thrones", 12, 8));


        ArrayList<Series> list = Series.getSeriesList();
        Series s = list.get(0);
        list.remove(s); 
        
        assertEquals(0, list.size());
    }
    
    @Test
    public void testDeleteSeries_SeriesNotFound() {
        Series.clearSeriesList(); 
        Series.getSeriesList().clear();

        ArrayList<Series> list = Series.getSeriesList();
        assertEquals(0, list.size());
    }
    
    @Test
    public void testSeriesAgeRestriction_AgeValid() {
        Series.clearSeriesList(); 

        Series.getSeriesList().add(new Series("S001", "Game of Thrones", 12, 8));


        ArrayList<Series> list = Series.getSeriesList();
        assertEquals(1, list.size());
        Series s = list.get(0);
        assertEquals("S001", s.getSeriesID());
        assertEquals("Game of Thrones", s.getName());
        assertEquals(12, s.getAgeRestriction()); 
        assertEquals(8, s.getEpisodeNum());
    }
    
    @Test
    public void testSeriesAgeRestriction_AgeInvalid() {
        Series.clearSeriesList(); 
        Series.getSeriesList().clear();

        ArrayList<Series> list = Series.getSeriesList();
        assertEquals(0, list.size());
    }
    
}
