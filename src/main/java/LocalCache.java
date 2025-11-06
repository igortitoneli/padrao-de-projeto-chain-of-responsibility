public class LocalCache extends Database {
    private static final LocalCache instance = new LocalCache();
    public static LocalCache getInstance() {
        return LocalCache.instance;
    }
    private LocalCache() {
        this.setNextDatabase(RamCache.getInstance());
        this.informationObj.put("LocalCache", "EncontrouNoLocalCache");
    }
}
