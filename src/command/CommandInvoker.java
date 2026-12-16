package command;

import java.util.Deque;
import java.util.List;

public class CommandInvoker {
    private Deque<Command> history;

    public void execute(Command c) {
        throw new UnsupportedOperationException("TODO");
    }

    public void undoLast() {
        throw new UnsupportedOperationException("TODO");
    }

    public List<String> getHistory() {
        throw new UnsupportedOperationException("TODO");
    }

    public void clearHistory() {
        throw new UnsupportedOperationException("TODO");
    }

    public boolean isEmpty() {
        throw new UnsupportedOperationException("TODO");
    }

    public int size() {
        throw new UnsupportedOperationException("TODO");
    }
}
