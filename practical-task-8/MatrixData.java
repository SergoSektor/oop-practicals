public class MatrixData {
    public static final IGenerator[] generators = {
        new ZeroGenerator(),
        new IdentityGenerator(),
        new DiagonalGenerator(),
        new RandomGenerator(),
        new EdgeRandomGenerator(),
        new AntiDiagonalGenerator()
    };
}
