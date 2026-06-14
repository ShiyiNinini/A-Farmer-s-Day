package game.backend.engine;

import edu.monash.fit2099.engine.displays.Display;

import java.util.ArrayList;
import java.util.List;

public class WebDisplay extends Display {
    private final List<String> lines = new ArrayList<>();

    @Override
    public void print(String s) {
        append(s);
    }

    @Override
    public void println(String s) {
        lines.add(s);
    }

    @Override
    public void endLine() {
        lines.add("");
    }

    public List<String> drainLines() {
        List<String> copy = new ArrayList<>(lines);
        lines.clear();
        return copy;
    }

    private void append(String s) {
        if (lines.isEmpty()) {
            lines.add(s);
        } else {
            int last = lines.size() - 1;
            lines.set(last, lines.get(last) + s);
        }
    }
}
