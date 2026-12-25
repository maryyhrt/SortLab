import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class SortLabGUI extends JFrame {

    private JTextField inputField;
    private JComboBox<String> algorithmBox;
    private JSlider sizeSlider;
    private JSlider speedSlider;
    private JLabel statusLabel;
    private JLabel timeLabel;
    private SortingPanel sortingPanel;

    private int[] numbers = {};
    private boolean sorting = false;

    public SortLabGUI() {
        setTitle("SortLab - Sorting Visualizer");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(
            BorderFactory.createEmptyBorder(25, 30, 25, 30)
        );

        JLabel title = new JLabel(
            "SortLab - Sorting Visualizer",
            SwingConstants.CENTER
        );

        title.setFont(new Font("SansSerif", Font.BOLD, 28));

        JLabel subtitle = new JLabel(
            "Explore sorting algorithms and multithreaded processing",
            SwingConstants.CENTER
        );

        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 13));

        JPanel header = new JPanel(new GridLayout(2, 1, 5, 5));
        header.setBackground(Color.WHITE);
        header.add(title);
        header.add(subtitle);

        mainPanel.add(header, BorderLayout.NORTH);

        sortingPanel = new SortingPanel();
        sortingPanel.setPreferredSize(new Dimension(900, 350));

        JPanel visualizationContainer = new JPanel(new BorderLayout());
        visualizationContainer.setBackground(Color.WHITE);
        visualizationContainer.setBorder(
            BorderFactory.createLineBorder(
                new Color(230, 230, 230)
            )
        );
        visualizationContainer.add(sortingPanel, BorderLayout.CENTER);

        mainPanel.add(visualizationContainer, BorderLayout.CENTER);

        JPanel controls = createControls();

        JPanel bottom = new JPanel(new GridLayout(2, 1, 5, 5));
        bottom.setBackground(Color.WHITE);
        bottom.add(controls);

        JPanel information = new JPanel(new FlowLayout(FlowLayout.LEFT));
        information.setBackground(Color.WHITE);

        statusLabel = new JLabel("Status: Ready");
        timeLabel = new JLabel("Elapsed time: --");

        information.add(statusLabel);
        information.add(Box.createHorizontalStrut(30));
        information.add(timeLabel);

        bottom.add(information);

        mainPanel.add(bottom, BorderLayout.SOUTH);

        setContentPane(mainPanel);

        generateRandomNumbers();
    }

    private JPanel createControls() {

        JPanel panel = new JPanel(new GridLayout(2, 3, 12, 10));
        panel.setBackground(Color.WHITE);
        panel.setBorder(
            BorderFactory.createTitledBorder("Controls")
        );

        algorithmBox = new JComboBox<>(
            new String[]{
                "Bubble Sort",
                "Parallel Merge Sort"
            }
        );

        sizeSlider = new JSlider(10, 100, 40);
        sizeSlider.setMajorTickSpacing(30);
        sizeSlider.setPaintTicks(true);

        speedSlider = new JSlider(1, 100, 50);
        speedSlider.setMajorTickSpacing(25);
        speedSlider.setPaintTicks(true);

        inputField = new JTextField();

        JButton randomButton = new JButton("Generate Random");
        JButton startButton = new JButton("Start Sorting");
        JButton resetButton = new JButton("Reset");

        randomButton.addActionListener(e -> generateRandomNumbers());

        startButton.addActionListener(e -> startSorting());

        resetButton.addActionListener(e -> reset());

        panel.add(createLabeledPanel("Algorithm", algorithmBox));
        panel.add(createLabeledPanel("Array Size", sizeSlider));
        panel.add(createLabeledPanel("Animation Speed", speedSlider));
        panel.add(createLabeledPanel("Enter numbers", inputField));
        panel.add(randomButton);
        panel.add(startButton);

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(Color.WHITE);
        wrapper.add(panel, BorderLayout.CENTER);
        wrapper.add(resetButton, BorderLayout.SOUTH);

        return wrapper;
    }

    private JPanel createLabeledPanel(String label, JComponent component) {

        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBackground(Color.WHITE);

        panel.add(new JLabel(label), BorderLayout.NORTH);
        panel.add(component, BorderLayout.CENTER);

        return panel;
    }

    private void generateRandomNumbers() {

        if (sorting) {
            return;
        }

        int size = sizeSlider.getValue();
        Random random = new Random();

        numbers = new int[size];

        for (int i = 0; i < size; i++) {
            numbers[i] = random.nextInt(100) + 1;
        }

        inputField.setText("");

        sortingPanel.setNumbers(numbers);

        statusLabel.setText("Status: Random numbers generated");
        timeLabel.setText("Elapsed time: --");
    }

    private void startSorting() {

        if (sorting) {
            return;
        }

        String input = inputField.getText().trim();

        if (!input.isEmpty()) {
            try {
                numbers = InputHandler.parseInput(input);
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Invalid Input",
                    JOptionPane.ERROR_MESSAGE
                );
                return;
            }
        }

        if (numbers.length == 0) {
            JOptionPane.showMessageDialog(
                this,
                "Please enter numbers or generate a random array."
            );
            return;
        }

        String algorithm = (String) algorithmBox.getSelectedItem();

        if ("Parallel Merge Sort".equals(algorithm)) {
            JOptionPane.showMessageDialog(
                this,
                "Parallel Merge Sort will be connected to the team "
                + "coordinator when its implementation is ready."
            );
            return;
        }

        sorting = true;
        statusLabel.setText("Status: Sorting...");
        long startTime = System.nanoTime();

        int[] data = numbers.clone();

        SwingWorker<int[], int[]> worker = new SwingWorker<>() {

            @Override
            protected int[] doInBackground() throws Exception {

                for (int i = 0; i < data.length - 1; i++) {

                    for (int j = 0; j < data.length - i - 1; j++) {

                        if (data[j] > data[j + 1]) {
                            int temp = data[j];
                            data[j] = data[j + 1];
                            data[j + 1] = temp;

                            publish(data.clone());

                            int delay = 101 - speedSlider.getValue();
                            Thread.sleep(delay);
                        }
                    }
                }

                return data;
            }

            @Override
            protected void process(java.util.List<int[]> updates) {
                sortingPanel.setNumbers(
                    updates.get(updates.size() - 1)
                );
            }

            @Override
            protected void done() {
                try {
                    numbers = get();
                    sortingPanel.setNumbers(numbers);

                    double elapsed =
                        (System.nanoTime() - startTime) / 1_000_000.0;

                    statusLabel.setText("Status: Completed");
                    timeLabel.setText(
                        String.format("Elapsed time: %.2f ms", elapsed)
                    );

                } catch (Exception ex) {
                    statusLabel.setText("Status: Error");
                    JOptionPane.showMessageDialog(
                        SortLabGUI.this,
                        "Sorting failed: " + ex.getMessage()
                    );
                } finally {
                    sorting = false;
                }
            }
        };

        worker.execute();
    }

    private void reset() {

        if (sorting) {
            return;
        }

        numbers = new int[0];

        inputField.setText("");
        sortingPanel.setNumbers(numbers);

        statusLabel.setText("Status: Ready");
        timeLabel.setText("Elapsed time: --");
    }

    private class SortingPanel extends JPanel {

        private int[] values = {};

        public SortingPanel() {
            setBackground(Color.WHITE);
        }

        public void setNumbers(int[] values) {
            this.values = values.clone();
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            if (values.length == 0) {
                return;
            }

            Graphics2D g2 = (Graphics2D) g.create();

            int width = getWidth();
            int height = getHeight();

            int max = 1;

            for (int value : values) {
                max = Math.max(max, value);
            }

            int barWidth = Math.max(1, width / values.length);

            for (int i = 0; i < values.length; i++) {

                int barHeight =
                    (int) ((values[i] / (double) max) * (height - 30));

                int x = i * barWidth;
                int y = height - barHeight;

                g2.setColor(new Color(65, 65, 65));

                g2.fillRoundRect(
                    x,
                    y,
                    Math.max(1, barWidth - 2),
                    barHeight,
                    4,
                    4
                );
            }

            g2.dispose();
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            SortLabGUI gui = new SortLabGUI();
            gui.setVisible(true);
        });
    }
}