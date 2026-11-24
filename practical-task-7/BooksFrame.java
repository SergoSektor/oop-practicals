import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.util.Enumeration;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.KeyStroke;

public class BooksFrame extends JFrame {
    private DefaultListModel<String> availableModel;
    private DefaultListModel<String> selectedModel;
    private JList<String> availableList;
    private JList<String> selectedList;

    private JButton saveButton;
    private JButton resetButton;
    private JButton takeButton;
    private JButton takeAllButton;
    private JButton returnButton;
    private JButton returnAllButton;
    private JLabel statusLabel;

    public BooksFrame() {
        super("Выбор книг");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(640, 440);
        setLocation(400, 250);
        setLayout(new BorderLayout());

        createMenuBar();
        createToolbar();
        createListsPanel();
        createStatusBar();
        createToolbarListeners();
        createButtonsListeners();
        updateStatus();
    }

    private void createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        setJMenuBar(menuBar);

        JMenu fileMenu = new JMenu("File");
        menuBar.add(fileMenu);

        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0));
        exitItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int option = JOptionPane.showConfirmDialog(BooksFrame.this,
                        "Вы уверены, что хотите выйти?", "Подтверждение выхода",
                        JOptionPane.OK_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE);
                if (option == JOptionPane.OK_OPTION) {
                    System.exit(0);
                }
            }
        });
        fileMenu.add(exitItem);
    }

    private void createToolbar() {
        saveButton = new JButton("Save");
        resetButton = new JButton("Reset");

        JPanel toolbar = new JPanel(new FlowLayout());
        toolbar.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        toolbar.add(saveButton);
        toolbar.add(resetButton);
        add(toolbar, BorderLayout.NORTH);
    }

    private void createListsPanel() {
        availableModel = new DefaultListModel<String>();
        for (String book : BookBase.getBooks()) {
            availableModel.addElement(book);
        }
        selectedModel = new DefaultListModel<String>();

        availableList = new JList<String>(availableModel);
        availableList.setToolTipText("Доступные книги");

        selectedList = new JList<String>(selectedModel);
        selectedList.setToolTipText("Выбранные книги");

        JScrollPane availableScroll = new JScrollPane(availableList);
        availableScroll.setBorder(BorderFactory.createTitledBorder("Доступные книги"));

        JScrollPane selectedScroll = new JScrollPane(selectedList);
        selectedScroll.setBorder(BorderFactory.createTitledBorder("Выбранные книги"));

        JPanel listsPanel = new JPanel(new GridLayout(1, 3));
        listsPanel.add(availableScroll);
        listsPanel.add(createButtonsPanel());
        listsPanel.add(selectedScroll);
        add(listsPanel, BorderLayout.CENTER);
    }

    private JPanel createButtonsPanel() {
        JPanel buttonsPanel = new JPanel(new GridLayout(4, 1));
        buttonsPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));

        takeButton = new JButton(">");
        takeButton.setToolTipText("Добавить выделенные книги");

        takeAllButton = new JButton(">>");
        takeAllButton.setToolTipText("Добавить все книги");

        returnButton = new JButton("<");
        returnButton.setToolTipText("Вернуть выделенные книги");

        returnAllButton = new JButton("<<");
        returnAllButton.setToolTipText("Вернуть все книги");

        buttonsPanel.add(takeButton);
        buttonsPanel.add(takeAllButton);
        buttonsPanel.add(returnButton);
        buttonsPanel.add(returnAllButton);
        return buttonsPanel;
    }

    private void createStatusBar() {
        statusLabel = new JLabel();
        statusLabel.setBorder(BorderFactory.createEmptyBorder(4, 6, 4, 6));
        add(statusLabel, BorderLayout.SOUTH);
    }

    private void createToolbarListeners() {
        saveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (selectedModel.isEmpty()) {
                    JOptionPane.showMessageDialog(BooksFrame.this,
                            "Список выбранных книг пуст.", "Выбраны следующие книги:",
                            JOptionPane.INFORMATION_MESSAGE);
                    return;
                }

                StringBuilder all = new StringBuilder();
                for (int i = 0; i < selectedModel.size(); i++) {
                    all.append(selectedModel.getElementAt(i)).append('\n');
                }
                JOptionPane.showMessageDialog(BooksFrame.this, all.toString(),
                        "Выбраны следующие книги:", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        resetButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                selectedModel.removeAllElements();
                availableModel.removeAllElements();
                for (String book : BookBase.getBooks()) {
                    availableModel.addElement(book);
                }
                updateStatus();
            }
        });
    }

    private void createButtonsListeners() {
        takeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                List<String> selection = availableList.getSelectedValuesList();
                for (String book : selection) {
                    selectedModel.addElement(book);
                }
                for (String book : selection) {
                    availableModel.removeElement(book);
                }
                updateStatus();
            }
        });

        returnButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                List<String> selection = selectedList.getSelectedValuesList();
                for (String book : selection) {
                    availableModel.addElement(book);
                }
                for (String book : selection) {
                    selectedModel.removeElement(book);
                }
                updateStatus();
            }
        });

        takeAllButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Enumeration<String> elements = availableModel.elements();
                while (elements.hasMoreElements()) {
                    selectedModel.addElement(elements.nextElement());
                }
                availableModel.removeAllElements();
                updateStatus();
            }
        });

        returnAllButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Enumeration<String> elements = selectedModel.elements();
                while (elements.hasMoreElements()) {
                    availableModel.addElement(elements.nextElement());
                }
                selectedModel.removeAllElements();
                updateStatus();
            }
        });
    }

    private void updateStatus() {
        statusLabel.setText("Доступно: " + availableModel.size()
                + "    Выбрано: " + selectedModel.size());
    }
}
