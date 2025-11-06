import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

public class DatabaseTest {

    @Test
    public void deveRetornarNulo() {
        assertNull(LocalCache.getInstance().getInformation("NaoEstaNaDatabase"));
    }

    @Test
    public void deveEncontrarNaCloudDatabase() {
        assertEquals("EncontrouNaCloudDatabase", LocalCache.getInstance().getInformation("CloudDatabase"));
    }

    @Test
    public void deveEncontrarNaRamCache() {
        assertEquals("EncontrouNaRamCache", LocalCache.getInstance().getInformation("RamCache"));
    }


    @Test
    public void deveEncontrarNoLocalCache() {
        assertEquals("EncontrouNoLocalCache", LocalCache.getInstance().getInformation("LocalCache"));
    }
}
