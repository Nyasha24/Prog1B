package st10456923.poe;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

class SeriesModelJUnitTest {

    SeriesModel model;

    @BeforeEach
    void setUp() {
        // empty model for testing
        model = new SeriesModel("", "", "", "");
    }

    @Test
    void testAddSeries() {
        String simulatedInput = "S01\nMySeries\n10\n12\n";
        System.setIn(new ByteArrayInputStream(simulatedInput.getBytes()));

        model.addSeries();

        assertEquals(1, model.seriesList.size());
        SeriesModel s = model.seriesList.get(0);
        assertEquals("S01", s.SeriesId);
        assertEquals("MySeries", s.SeriesName);
        assertEquals("10", s.SeriesAge);
        assertEquals("12", s.SeriesNumberOfEpisodes);
    }

    @Test
    void testSearchSeriesFound() {
        model.seriesList.add(new SeriesModel("S01", "MySeries", "10", "12"));

        String simulatedInput = "S01\n";
        System.setIn(new ByteArrayInputStream(simulatedInput.getBytes()));

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output));

        model.SearchSeries();

        String out = output.toString();
        assertTrue(out.contains("Series Found"));
        assertTrue(out.contains("MySeries"));
    }

    @Test
    void testUpdateSeries() {
        model.seriesList.add(new SeriesModel("S01", "OldName", "8", "10"));

        String simulatedInput = "S01\nS02\nNewName\n12\n15\n";
        System.setIn(new ByteArrayInputStream(simulatedInput.getBytes()));

        model.UpdateSeries();

        SeriesModel updated = model.seriesList.get(0);
        assertEquals("S02", updated.SeriesId);
        assertEquals("NewName", updated.SeriesName);
        assertEquals("12", updated.SeriesAge);
        assertEquals("15", updated.SeriesNumberOfEpisodes);
    }

    @Test
    void testDeleteSeries() {
        model.seriesList.add(new SeriesModel("S01", "MySeries", "10", "12"));

        String simulatedInput = "S01\n";
        System.setIn(new ByteArrayInputStream(simulatedInput.getBytes()));

        model.deleteSeries();

        assertTrue(model.seriesList.isEmpty());
    }

    @Test
    void testPrintSeriesReport() {
        model.seriesList.add(new SeriesModel("S01", "MySeries", "10", "12"));

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output));

        model.printSeriesReport();

        String out = output.toString();
        assertTrue(out.contains("MySeries"));
        assertTrue(out.contains("Series ID: S01"));
    }
}
