package eldiron;

// Stub classes for dependencies
class TheDraw2D {
    public TheDraw2D() {}
    public void addFontData(byte[] data) {
        // Stub: Add font data
    }
}
class TheUIContext {
    public TheUIContext() {}
}

public class TheContext {
    public int width;
    public int height;
    public float scaleFactor;

    public TheDraw2D draw;
    public TheUIContext ui;

    public TheCursorIcon cursorIcon;
    public boolean cursorChanged;
    public boolean cursorVisible;
    public boolean cursorVisibleChanged;

    public TheContext(int width, int height, float scaleFactor) {
        this.width = width;
        this.height = height;
        this.scaleFactor = scaleFactor;
        this.draw = new TheDraw2D();
        this.ui = new TheUIContext();
        this.cursorIcon = TheCursorIcon.DEFAULT;
        this.cursorChanged = false;
        this.cursorVisible = true;
        this.cursorVisibleChanged = false;
    }

    public void setCursorIcon(TheCursorIcon icon) {
        if (this.cursorIcon != icon) {
            this.cursorIcon = icon;
            this.cursorChanged = true;
        }
    }

    public TheCursorIcon getCursorIcon() {
        return this.cursorIcon;
    }

    public boolean isCursorChanged() {
        return this.cursorChanged;
    }

    public void resetCursorChanged() {
        this.cursorChanged = false;
    }

    public void setCursorVisible(boolean visible) {
        if (this.cursorVisible != visible) {
            this.cursorVisible = visible;
            this.cursorVisibleChanged = true;
        }
    }

    public boolean isCursorVisible() {
        return this.cursorVisible;
    }

    public boolean isCursorVisibleChanged() {
        return this.cursorVisibleChanged;
    }

    public void resetCursorVisibleChanged() {
        this.cursorVisibleChanged = false;
    }

    public long getTime() {
        return System.currentTimeMillis();
    }

    // Conditional UI context (feature flag in Rust, always present in Java)
    // Already included: public TheUIContext ui;

    // Improved font loading stub to match Rust logic
    public void loadSystemFonts(String[] fontNames) {
        if (fontNames == null || fontNames.length == 0) {
            return;
        }
        for (String fontName : fontNames) {
            // In Rust, would use system font APIs. Here, simulate loading font data.
            byte[] fontData = new byte[0]; // Placeholder for actual font bytes
            this.draw.addFontData(fontData);
            // Only load one font per script, as in Rust
            break;
        }
    }
}

enum TheCursorIcon {
    DEFAULT,
    CROSSHAIR,
    HAND,
    ARROW,
    TEXT,
    WAIT,
    HELP,
    PROGRESS,
    NOT_ALLOWED,
    CONTEXT_MENU,
    CELL,
    VERTICAL_TEXT,
    ALIAS,
    COPY,
    NO_DROP,
    GRAB,
    GRABBING,
    ALL_SCROLL,
    ZOOM_IN,
    ZOOM_OUT,
    E_RESIZE,
    N_RESIZE,
    NE_RESIZE,
    NW_RESIZE,
    S_RESIZE,
    SE_RESIZE,
    SW_RESIZE,
    W_RESIZE,
    EW_RESIZE,
    NS_RESIZE,
    NESW_RESIZE,
    NWSERESIZE,
    COL_RESIZE,
    ROW_RESIZE
}