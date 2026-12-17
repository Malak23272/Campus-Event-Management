package command;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Objects;

public class CommandInvoker {
    private Deque<Command> history;

    public CommandInvoker() {
        this.history = new ArrayDeque<>();
    }

    public void execute(Command c) {
        Objects.requireNonNull(c, "Command cannot be null.");
        c.execute();
        history.push(c);
    }

    public void undoLast() {
        if (history.isEmpty()) {
            throw new IllegalStateException("No commands to undo.");
        }
        Command last = history.peek();
        last.undo();
        history.pop();
    }

    public List<String> getHistory() {
        List<String> descriptions = new ArrayList<>(history.size());
        for (Command cmd : history) {
            descriptions.add(cmd.description());
        }
        return descriptions;
    }

    public void clearHistory() {
        history.clear();
    }

    public boolean isEmpty() {
        return history.isEmpty();
    }

    public int size() {
        return history.size();
    }
}
