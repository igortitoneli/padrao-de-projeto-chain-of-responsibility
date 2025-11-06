public class CloudDatabase extends Database {
    private static final CloudDatabase instance = new CloudDatabase();
    public static CloudDatabase getInstance() {
        return CloudDatabase.instance;
    }
    public CloudDatabase() {
        this.informationObj.put("CloudDatabase", "EncontrouNaCloud");
        this.informationObj.put("LocalCache", "EncontrouNoLocalCache");
        this.informationObj.put("RamCache", "EncontrouNoRamCache");
    }
}
