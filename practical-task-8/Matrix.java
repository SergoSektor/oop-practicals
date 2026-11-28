import java.util.ArrayList;

public class Matrix {
    private final int size = 10;
    private long[][] contents;
    private IGenerator generator;
    private final ArrayList<IMatrixListener> listeners = new ArrayList<IMatrixListener>();

    public Matrix(IGenerator generator) {
        this.generator = generator;
        contents = new long[size][size];
    }

    public int getSize() {
        return size;
    }

    public void setGenerator(IGenerator generator) {
        this.generator = generator;
    }

    public void addListener(IMatrixListener listener) {
        listeners.add(listener);
    }

    public void update() {
        contents = new long[size][size];
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                contents[i][j] = generator.getElement(i, j, size);
            }
        }
        notifyAboutUpdate();
    }

    private void notifyAboutUpdate() {
        for (IMatrixListener listener : listeners) {
            listener.matrixUpdated(this);
        }
    }

    public long getValue(int i, int j) {
        return contents[i][j];
    }
}
