package eldiron;

import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;

public class ShapePicker {
    public String id;
    public Map<String, ShapeType> shapeMap;
    public Map<String, String> shapeText;
    public String filter;
    public byte filterRole;
    public float zoom;
    public List<EffectWrapper> effects;
    public ShapeType currShapeType;
    public Map<ShapeType, Shape> shapes;

    public ShapePicker(String id) {
        this.id = id;
        this.shapeMap = new HashMap<>();
        this.shapeText = new HashMap<>();
        this.filter = "";
        this.filterRole = 0;
        this.zoom = 1.0f;
        this.effects = new ArrayList<>();
        this.effects.add(new RusterixLight(LightType.POINT));
        this.effects.add(new RusterixLight(LightType.AREA));
        this.effects.add(new RusterixLight(LightType.DAYLIGHT));
        this.currShapeType = null;
        this.shapes = new HashMap<>();
        shapes.put(ShapeType.CIRCLE, new Shape(ShapeType.CIRCLE));
        shapes.put(ShapeType.STAR, new Shape(ShapeType.STAR));
        shapes.put(ShapeType.BRICKS, new Shape(ShapeType.BRICKS));
    }
}

enum ShapeType { CIRCLE, STAR, BRICKS }
class Shape {
    public ShapeType type;
    public Shape(ShapeType type) { this.type = type; }
}
interface EffectWrapper {}
class RusterixLight implements EffectWrapper {
    public LightType type;
    public RusterixLight(LightType type) { this.type = type; }
}
enum LightType { POINT, AREA, DAYLIGHT }
