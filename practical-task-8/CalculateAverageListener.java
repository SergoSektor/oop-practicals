import java.util.Locale;

public class CalculateAverageListener extends AbstractTextMatrixListener {
    private long sum;

    @Override
    protected void initialization(Matrix matrix) {
        sum = 0;
    }

    @Override
    protected void nextStep(Matrix matrix, int i, int j) {
        sum += matrix.getValue(i, j);
    }

    @Override
    protected void finalization(Matrix matrix) {
        int count = matrix.getSize() * matrix.getSize();
        double average = (double) sum / count;
        setText(String.format(Locale.ROOT, "Avg=%.2f", average));
    }
}
