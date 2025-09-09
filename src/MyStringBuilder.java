import java.util.Arrays;
import java.util.Stack;

public class MyStringBuilder {
    public record SnapshotDTO(char[] state, int length) {}
    private char[] builder = new char[16];
    private int length = 0;
    private Stack<SnapshotDTO> history = new Stack<>();

    private void ensureCapacity(int min) {
        if (min > builder.length) {
            int newCapacity = Math.max(builder.length * 2, min);
            builder = Arrays.copyOf(builder, newCapacity);
        }
    }

    private void saveSnapshot() {
        char[] snapshot = Arrays.copyOf(builder, length);
        history.push(new SnapshotDTO(snapshot, length));
    }

    public MyStringBuilder myAdd(String str) {
        saveSnapshot();
        if (str == null) {str = "null";}
        int strLength = str.length();
        ensureCapacity(length + strLength);
        for (int i = 0; i < strLength; i++) {
            builder[length++] = str.charAt(i);
        }
        return this;
    }

    public boolean undo() {
        if (!history.isEmpty()) {
            SnapshotDTO snapshot = history.pop();
            builder = snapshot.state();
            length = snapshot.length();
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return new String(builder, 0, length);
    }
}