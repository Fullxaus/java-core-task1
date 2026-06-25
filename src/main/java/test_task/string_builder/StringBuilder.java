package test_task.string_builder;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;


public class StringBuilder {

    private static final int DEFAULT_CAPACITY = 16;

    private char[] value;
    private int count;
    private final Deque<Snapshot> snapshots = new ArrayDeque<>();

    public StringBuilder() {
        value = new char[DEFAULT_CAPACITY];
        count = 0;
    }

    public StringBuilder(String initial) {
        int length = initial.length();
        value = new char[Math.max(DEFAULT_CAPACITY, length + 16)];
        initial.getChars(0, length, value, 0);
        count = length;
    }

    public StringBuilder append(String text) {
        if (text == null) {
            text = "null";
        }

        saveSnapshot();
        int length = text.length();
        ensureCapacity(count + length);
        text.getChars(0, length, value, count);
        count += length;
        return this;
    }

    public StringBuilder append(char ch) {
        saveSnapshot();
        ensureCapacity(count + 1);
        value[count++] = ch;
        return this;
    }

    public void undo() {
        if (snapshots.isEmpty()) {
            throw new IllegalStateException("Нет операций для отмены");
        }

        Snapshot snapshot = snapshots.pop();
        value = snapshot.value;
        count = snapshot.count;
    }

    public int length() {
        return count;
    }

    @Override
    public String toString() {
        return new String(value, 0, count);
    }

    private void saveSnapshot() {
        snapshots.push(new Snapshot(value, count));
    }

    private void ensureCapacity(int minimumCapacity) {
        if (minimumCapacity <= value.length) {
            return;
        }

        int newCapacity = value.length * 2 + 2;
        if (newCapacity < minimumCapacity) {
            newCapacity = minimumCapacity;
        }
        value = Arrays.copyOf(value, newCapacity);
    }

    /**
     * Snapshot — снимок внутреннего состояния на момент перед изменением.
     */
    private static class Snapshot {
        private final char[] value;
        private final int count;

        private Snapshot(char[] value, int count) {
            this.value = Arrays.copyOf(value, count);
            this.count = count;
        }
    }
}
