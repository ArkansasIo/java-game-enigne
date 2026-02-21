package eldiron;

public class UpdateTracker {
    private long nextRedrawUpdate;
    private long nextTickUpdate;

    public UpdateTracker() {
        long now = System.currentTimeMillis();
        this.nextRedrawUpdate = now;
        this.nextTickUpdate = now;
    }

    public boolean[] update(long redrawMs, long tickMs) {
        boolean redrawUpdate = false;
        boolean tickUpdate = false;
        long now = System.currentTimeMillis();
        long redrawPeriod = Math.max(redrawMs, 1);
        long tickPeriod = Math.max(tickMs, 1);

        if (now - nextRedrawUpdate >= redrawPeriod) {
            redrawUpdate = true;
            nextRedrawUpdate = now;
        }
        if (now - nextTickUpdate >= tickPeriod) {
            tickUpdate = true;
            nextTickUpdate = now;
        }
        return new boolean[] {redrawUpdate, tickUpdate};
    }
}
