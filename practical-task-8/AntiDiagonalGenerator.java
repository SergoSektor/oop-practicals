public class AntiDiagonalGenerator implements IGenerator {
    @Override
    public String getName() {
        return "Обратная диагональная";
    }

    @Override
    public long getElement(int i, int j, int size) {
        return i + j == size - 1 ? (long) Math.floor(Math.random() * 100) : 0;
    }
}
