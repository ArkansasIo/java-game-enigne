package eldiron;

public class Sidebar {
    public int width;
    public Object currTilemapUuid;
    public boolean startup;

    public Sidebar() {
        this.width = 380;
        this.currTilemapUuid = null;
        this.startup = false;
    }
}

enum SidebarMode {
    REGION,
    CHARACTER,
    ITEM,
    TILEMAP,
    MODULE,
    SCREEN,
    ASSET,
    SHADER,
    ACTION,
    DEBUG,
    PALETTE
}
