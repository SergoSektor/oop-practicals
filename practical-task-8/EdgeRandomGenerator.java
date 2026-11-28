public class EdgeRandomGenerator implements IGenerator {
    @Override
    public String getName() {
        return "Случайные числа по краям";
    }

    @Override
    public long getElement(int i, int j, int size) {
        boolean edge = i == 0 || j == 0 || i == size - 1 || j == size - 1;
        return edge ? (long) Math.floor(Math.random() * 100) : 0;
    }
}
