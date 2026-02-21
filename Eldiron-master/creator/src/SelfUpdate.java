package eldiron;

public class SelfUpdateEvent {
    // Enum values as static fields
    public static final int ALREADY_UP_TO_DATE = 0;
    public static final int UPDATE_COMPLETED = 1;
    public static final int UPDATE_CONFIRM = 2;
    public static final int UPDATE_ERROR = 3;
    public static final int UPDATE_START = 4;
}

public class SelfUpdater {
    public String binName;
    public String currentVersion;
    public Object latestRelease;
    public boolean locked;
    public Object[] releaseList;
    public String repoName;
    public String repoOwner;

    public SelfUpdater(String repoOwner, String repoName, String binName) {
        this.binName = binName;
        this.currentVersion = "1.0.0"; // Stub for version
        this.latestRelease = null;
        this.locked = false;
        this.releaseList = new Object[0];
        this.repoName = repoName;
        this.repoOwner = repoOwner;
    }
}
