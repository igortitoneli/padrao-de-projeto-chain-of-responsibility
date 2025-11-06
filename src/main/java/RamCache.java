public class RamCache extends Database {
    private static final RamCache instance = new RamCache();
    public static RamCache getInstance() {
        return RamCache.instance;
    }
    public RamCache() {
        this.setNextDatabase(CloudDatabase.getInstance());
        this.informationObj.put("LocalCache", "EncontrouNoLocalCache");
        this.informationObj.put("RamCache", "EncontrouNoRamCache");
    }
}