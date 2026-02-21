package eldiron;

import java.util.ArrayList;
import java.util.List;

public class ActionList {
    public List<Action> actions;

    public ActionList() {
        actions = new ArrayList<>();
        // Add stub actions here, e.g.:
        actions.add(new EditingCamera());
        actions.add(new FirstPCamera());
        actions.add(new IsoCamera());
        actions.add(new OrbitCamera());
        // ...add other actions as needed
    }
}

// Stub Action interface and example actions
interface Action {}
class EditingCamera implements Action {}
class FirstPCamera implements Action {}
class IsoCamera implements Action {}
class OrbitCamera implements Action {}
// ...add other action classes as needed
