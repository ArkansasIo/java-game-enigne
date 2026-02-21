package eldiron;

import java.util.ArrayList;
import java.util.List;

public class Hud {
    public HudMode mode;
    public List<Object> iconRects;
    public int selectedIconIndex;
    public List<Object> subdivRects;
    public boolean showSoftrigs;
    public List<Object> posesRects;
    public Object addPoseRect;
    public Object playButtonRect;
    public Object timelineRect;
    public Object profile2dRect;
    public int[] mousePos;
    public boolean isPlaying;
    public Object lightIcon;

    public Hud() {
        this.mode = HudMode.SELECTION;
        this.iconRects = new ArrayList<>();
        this.selectedIconIndex = -1;
        this.subdivRects = new ArrayList<>();
        this.showSoftrigs = false;
        this.posesRects = new ArrayList<>();
        this.addPoseRect = null;
        this.playButtonRect = null;
        this.timelineRect = null;
        this.profile2dRect = null;
        this.mousePos = new int[] {0, 0};
        this.isPlaying = false;
        this.lightIcon = null;
    }
}

enum HudMode {
    SELECTION,
    VERTEX,
    LINEDEF,
    SECTOR,
    EFFECTS,
    RECT,
    TERRAIN,
    ENTITY
}
