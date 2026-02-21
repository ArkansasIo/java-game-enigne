package eldiron;

import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;

public class EffectPicker {
    public String id;
    public Map<String, EffectWrapper> effectsMap;
    public Map<String, String> effectsText;
    public String filter;
    public byte filterRole;
    public float zoom;
    public List<EffectWrapper> effects;
    public Object currMaterial;

    public EffectPicker(String id) {
        this.id = id;
        this.effectsMap = new HashMap<>();
        this.effectsText = new HashMap<>();
        this.filter = "";
        this.filterRole = 0;
        this.zoom = 1.0f;
        this.effects = new ArrayList<>();
        this.effects.add(new RusterixLight(LightType.POINT));
        this.effects.add(new RusterixLight(LightType.AREA));
        this.effects.add(new RusterixLight(LightType.DAYLIGHT));
        this.currMaterial = null;
    }
}

interface EffectWrapper {}
class RusterixLight implements EffectWrapper {
    public LightType type;
    public RusterixLight(LightType type) { this.type = type; }
}
enum LightType { POINT, AREA, DAYLIGHT }
