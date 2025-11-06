import java.util.HashMap;
import java.util.Map;

public abstract class Database {
    private Database nextDatabase;
    protected Map<String, String> informationObj = new HashMap<>();

    public void setNextDatabase(Database nextDatabase) {
        this.nextDatabase = nextDatabase;
    }

    public String getInformation(String key) {
        String value = informationObj.get(key);

        if (value == null && nextDatabase != null) {
            value = nextDatabase.getInformation(key);

            if (value != null) {
                informationObj.put(key, value);
            }
        }

        return value;
    }

}
