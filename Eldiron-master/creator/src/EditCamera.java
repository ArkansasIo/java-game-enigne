package eldiron;

public class EditCamera {
    public OrbitCamera orbitCamera;
    public IsoCamera isoCamera;
    public FirstPCamera firstpCamera;
    public CustomMoveAction moveAction;
    public int[] lastMouse;

    public EditCamera() {
        this.orbitCamera = new OrbitCamera();
        this.isoCamera = new IsoCamera();
        this.firstpCamera = new FirstPCamera();
        this.moveAction = null;
        this.lastMouse = null;
    }
}

enum CustomMoveAction {
    FORWARD,
    BACKWARD,
    LEFT,
    RIGHT
}

class OrbitCamera {}
class IsoCamera {}
class FirstPCamera {}
// ...add other camera classes as needed
