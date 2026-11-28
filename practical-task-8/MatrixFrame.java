import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class MatrixFrame extends JFrame {
    private final Matrix matrix;
    private final JComboBox<String> generatorCombo;
    private final DisplayMatrixListener matrixArea;

    public MatrixFrame() {
        super("Демонстрация паттернов проектирования");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(760, 460);
        setLocation(400, 200);
        setLayout(new BorderLayout());

        matrix = new Matrix(MatrixData.generators[0]);

        generatorCombo = new JComboBox<String>();
        for (IGenerator generator : MatrixData.generators) {
            generatorCombo.addItem(generator.getName());
        }

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        topPanel.add(new JLabel("Тип матрицы:"));
        topPanel.add(generatorCombo);
        add(topPanel, BorderLayout.NORTH);

        matrixArea = new DisplayMatrixListener();
        JScrollPane matrixScroll = new JScrollPane(matrixArea);
        matrixScroll.setBorder(BorderFactory.createTitledBorder("Матрица"));

        CalculateMaxListener maxListener = new CalculateMaxListener();
        CalculateSumListener sumListener = new CalculateSumListener();
        CalculateTraceListener traceListener = new CalculateTraceListener();
        CalculateAverageListener averageListener = new CalculateAverageListener();

        JPanel statisticsPanel = new JPanel(new GridLayout(4, 1, 0, 8));
        statisticsPanel.setPreferredSize(new Dimension(210, 0));
        statisticsPanel.add(createStatisticsArea(maxListener, "Максимум"));
        statisticsPanel.add(createStatisticsArea(sumListener, "Сумма"));
        statisticsPanel.add(createStatisticsArea(traceListener, "След"));
        statisticsPanel.add(createStatisticsArea(averageListener, "Среднее"));

        JPanel contentPanel = new JPanel(new BorderLayout(10, 0));
        contentPanel.setBorder(BorderFactory.createEmptyBorder(0, 8, 8, 8));
        contentPanel.add(matrixScroll, BorderLayout.CENTER);
        contentPanel.add(statisticsPanel, BorderLayout.EAST);
        add(contentPanel, BorderLayout.CENTER);

        matrix.addListener(matrixArea);
        matrix.addListener(maxListener);
        matrix.addListener(sumListener);
        matrix.addListener(traceListener);
        matrix.addListener(averageListener);

        generatorCombo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                matrix.setGenerator(MatrixData.generators[generatorCombo.getSelectedIndex()]);
                matrix.update();
            }
        });

        matrix.update();
    }

    private JTextArea createStatisticsArea(AbstractTextMatrixListener listener, String title) {
        listener.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 15));
        listener.setBorder(BorderFactory.createTitledBorder(title));
        return listener;
    }
}
