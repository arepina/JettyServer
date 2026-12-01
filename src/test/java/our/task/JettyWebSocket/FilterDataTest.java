package our.task.JettyWebSocket;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;

public class FilterDataTest {
    @Test
    public void retainsTheProductAndScoreForTheMatchingRow() {
        Product match = new Product("", "", "matched", "", 1.0, 7, "", "", "");
        List<String> requestedIds = new ArrayList<>();
        DB previousDb = NMCK.db;
        NMCK.db = new DB() {
            @Override
            Product getProduct(String id) {
                requestedIds.add(id);
                return match;
            }
        };
        Map<String, String> matrix = new LinkedHashMap<>();
        matrix.put("first", "{0}");
        matrix.put("second", "{1}");

        try {
            List<Product> products = FilterData.filterByCos(
                    new ArrayList<>(Arrays.asList(0, 1)), matrix, 0.5,
                    new Integer[]{1, 0}, new ArrayList<>(Arrays.asList("header", "7", "8")));

            assertEquals(Arrays.asList("7"), requestedIds);
            assertEquals(1, products.size());
            assertSame(match, products.get(0));
            assertEquals(1.0, match.getCos(), 0.0);
        } finally {
            NMCK.db = previousDb;
        }
    }
}
