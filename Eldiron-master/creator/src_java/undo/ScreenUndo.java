package eldiron.undo;

import java.util.ArrayList;
import java.util.List;

public class ScreenUndo {
    public List<ScreenUndoAtom> stack;
    public int index;

    public ScreenUndo() {
        this.stack = new ArrayList<>();
        this.index = -1;
    }

    public boolean isEmpty() {
        return stack.isEmpty();
    }

    public void clear() {
        stack.clear();
        index = -1;
    }

    public boolean hasUndo() {
        return index >= 0;
    }

    public boolean hasRedo() {
        return index >= -1 && index < stack.size() - 1;
    }

    public void add(ScreenUndoAtom atom) {
        int toRemove = stack.size() - index - 1;
        for (int i = 0; i < toRemove; i++) {
            stack.remove(stack.size() - 1);
        }
        stack.add(atom);
        index++;
    }

    public void undo(Project project, TheUI ui, TheContext ctx) {
        if (index >= 0) {
            stack.get(index).undo(project, ui, ctx);
            index--;
        }
    }

    public void redo(Project project, TheUI ui, TheContext ctx) {
        if (index < stack.size() - 1) {
            index++;
            stack.get(index).redo(project, ui, ctx);
        }
    }

    public void truncateToLimit(int limit) {
        if (stack.size() > limit) {
            int excess = stack.size() - limit;
            for (int i = 0; i < excess; i++) {
                stack.remove(0);
            }
            index -= excess;
            if (index < -1) {
                index = -1;
            }
        }
    }

    public static void main(String[] args) {
        ScreenUndo undoStack = new ScreenUndo();
        System.out.println("Is empty: " + undoStack.isEmpty());
        undoStack.add(new ScreenUndoAtom());
        System.out.println("Has undo: " + undoStack.hasUndo());
        System.out.println("Has redo: " + undoStack.hasRedo());
        undoStack.undo(new Project(), new TheUI(), new TheContext());
        System.out.println("After undo, has undo: " + undoStack.hasUndo());
        undoStack.redo(new Project(), new TheUI(), new TheContext());
        System.out.println("After redo, has redo: " + undoStack.hasRedo());
        undoStack.truncateToLimit(0);
        System.out.println("After truncate, is empty: " + undoStack.isEmpty());
    }
}

// Stub for ScreenUndoAtom
class ScreenUndoAtom {
    public void undo(Project project, TheUI ui, TheContext ctx) {}
    public void redo(Project project, TheUI ui, TheContext ctx) {}
}
// Stub classes for dependencies
class Project {}
class TheUI {}
class TheContext {}