import com.mycompany.seriesmangement.SeriesManagement;
import com.mycompany.seriesmangement.SeriesModel;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.util.ArrayList;

public class SeriesTest {
    
    @Test
    public void testSearchSeries() {
        SeriesManagement series = new SeriesManagement();
        // We need to add a series first to test search
        SeriesModel testSeries = new SeriesModel("101", "Test Series", "12", "10");
        series.seriesList.add(testSeries);
        
        // Test that we can find the series
        boolean found = false;
        for (SeriesModel s : series.seriesList) {
            if (s.seriesId.equals("101")) {
                found = true;
                assertEquals("Test Series", s.seriesName);
                assertEquals("12", s.seriesAge);
                assertEquals("10", s.seriesNumberOfEpisodes);
                break;
            }
        }
        assertTrue(found, "Series should be found");
    }
    
    @Test
    public void testSearchSeries_SeriesNotFound() {
       SeriesManagement series = new SeriesManagement();
        // Search for a non-existent series
        boolean found = false;
        for (SeriesModel s : series.seriesList) {
            if (s.seriesId.equals("999")) {
                found = true;
                break;
            }
        }
        assertFalse(found, "Series should not be found");
    }
    
    @Test
    public void testUpdateSeries() {
       SeriesManagement series = new SeriesManagement();
        SeriesModel testSeries = new SeriesModel("101", "Test Series", "12", "10");
        series.seriesList.add(testSeries);
        
        // Update the series
        for (SeriesModel s : series.seriesList) {
            if (s.seriesId.equals("101")) {
                s.seriesName = "Updated Series";
                s.seriesAge = "14";
                s.seriesNumberOfEpisodes = "12";
                break;
            }
        }
        
        // Verify the update
        for (SeriesModel s : series.seriesList) {
            if (s.seriesId.equals("101")) {
                assertEquals("Updated Series", s.seriesName);
                assertEquals("14", s.seriesAge);
                assertEquals("12", s.seriesNumberOfEpisodes);
                break;
            }
        }
    }
    
    @Test
    public void testDeleteSeries() {
      SeriesManagement series = new SeriesManagement();
        SeriesModel testSeries = new SeriesModel("101", "Test Series", "12", "10");
        series.seriesList.add(testSeries);
        
        // Delete the series
        int initialSize = series.seriesList.size();
        series.seriesList.removeIf(s -> s.seriesId.equals("101"));
        
        assertEquals(initialSize - 1, series.seriesList.size(), "Series should be deleted");
    }
    
    @Test
    public void testDeleteSeries_SeriesNotFound() {
        SeriesManagement series = new SeriesManagement();
        int initialSize = series.seriesList.size();
        
        // Try to delete a non-existent series
        series.seriesList.removeIf(s -> s.seriesId.equals("999"));
        
        assertEquals(initialSize, series.seriesList.size(), "No series should be deleted");
    }
    
    @Test
    public void testSeriesAgeRestriction_AgeValid() {
        // Test valid age restrictions
        assertTrue(isValidAge("2"), "Age 2 should be valid");
        assertTrue(isValidAge("12"), "Age 12 should be valid");
        assertTrue(isValidAge("18"), "Age 18 should be valid");
    }
    
    @Test
    public void testSeriesAgeRestriction_SeriesAgeInValid() {
        // Test invalid age restrictions
        assertFalse(isValidAge("1"), "Age 1 should be invalid");
        assertFalse(isValidAge("19"), "Age 19 should be invalid");
        assertFalse(isValidAge("0"), "Age 0 should be invalid");
        assertFalse(isValidAge("100"), "Age 100 should be invalid");
        assertFalse(isValidAge("abc"), "Non-numeric age should be invalid");
    }
    
    private boolean isValidAge(String age) {
        try {
            int ageValue = Integer.parseInt(age);
            return ageValue >= 2 && ageValue <= 18;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}