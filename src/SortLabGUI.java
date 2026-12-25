import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.util.Arrays;
import java.util.Random;

public class SortLabGUI {

    private static final Color BG = new Color(20, 12, 26);
    private static final Color CARD = new Color(38, 24, 44);
    private static final Color PINK = new Color(255, 85, 170);
    private static final Color LIGHT_PINK = new Color(255, 190, 225);
    private static final Color MUTED = new Color(180, 155, 185);
    private static final Color GREEN = new Color(100, 230, 170);

    private static final int SIZE = 8;

    private static JLabel[] threadStatus = new JLabel[6];
    private static JTextArea resultArea;
    private static JTextField inputField;

    private static JButton startButton, resetButton, randomButton;

    private static JLabel timerLabel, finalStatus;
    private static JLabel insertionCounterLabel;
    private static JLabel bubbleCounterLabel;
    private static JLabel totalCounterLabel;

    private static JPanel chartPanel;

    private static int[] chartNumbers = new int[SIZE];
    private static int chartProgress = 100;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(SortLabGUI::createGUI);
    }

    private static void createGUI() {

        JFrame frame = new JFrame("SortLab | Midnight Rose");

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1100, 850);
        frame.setMinimumSize(new Dimension(850, 700));
        frame.setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout(18, 18));
        root.setBackground(BG);
        root.setBorder(new EmptyBorder(22, 25, 22, 25));

        // HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);

        JPanel brand = new JPanel(new GridLayout(2, 1, 3, 3));
        brand.setOpaque(false);

        JLabel title = createLabel("SORTLAB", 38, PINK);

        JLabel subtitle = createLabel(
                "MULTITHREADED SORTING EXPERIENCE", 12, MUTED);

        brand.add(title);
        brand.add(subtitle);

        JLabel edition = createLabel(
                "MIDNIGHT ROSE  ✦", 13, LIGHT_PINK);

        header.add(brand, BorderLayout.WEST);
        header.add(edition, BorderLayout.EAST);

        // MAIN CONTENT
        JPanel content = new JPanel();
        content.setOpaque(false);
        content.setLayout(
                new BoxLayout(content, BoxLayout.Y_AXIS));

        // INPUT CARD
        JPanel inputCard = createCard();
        inputCard.setLayout(new BorderLayout(12, 12));

        inputCard.add(
                createLabel("01  |  INPUT YOUR DATA", 18, PINK),
                BorderLayout.NORTH);

        inputField = new JTextField(
                "12, 5, 9, 2, 15, 3, 8, 1");

        inputField.setFont(
                new Font("Consolas", Font.PLAIN, 18));

        inputField.setForeground(LIGHT_PINK);
        inputField.setBackground(new Color(27, 17, 33));
        inputField.setCaretColor(PINK);

        inputField.setBorder(
                new CompoundBorder(
                        new LineBorder(new Color(150, 65, 120), 1),
                        new EmptyBorder(11, 13, 11, 13)));

        startButton = new JButton("START SORTING");
        resetButton = new JButton("RESET");
        randomButton = new JButton("RANDOM DATA");

        styleButton(startButton, new Color(220, 55, 145));
        styleButton(resetButton, new Color(90, 55, 100));
        styleButton(randomButton, new Color(155, 65, 125));

        JPanel buttons = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 8, 0));

        buttons.setOpaque(false);
        buttons.add(randomButton);
        buttons.add(resetButton);
        buttons.add(startButton);

        JPanel inputArea = new JPanel(
                new BorderLayout(8, 8));

        inputArea.setOpaque(false);
        inputArea.add(inputField, BorderLayout.CENTER);
        inputArea.add(buttons, BorderLayout.SOUTH);

        inputCard.add(inputArea, BorderLayout.CENTER);

        // THREAD MONITOR
        JPanel threadsCard = createCard();

        threadsCard.setLayout(
                new BorderLayout(12, 12));

        threadsCard.add(
                createLabel("02  |  THREAD MONITOR", 18, PINK),
                BorderLayout.NORTH);

        JPanel threadsGrid = new JPanel(
                new GridLayout(3, 2, 10, 10));

        threadsGrid.setOpaque(false);

        String[] threadNames = {
                "01  INPUT THREAD",
                "02  SPLIT THREAD",
                "03  INSERTION SORT",
                "04  BUBBLE SORT",
                "05  MERGE THREAD",
                "06  VERIFICATION"
        };

        for (int i = 0; i < threadNames.length; i++) {

            JPanel item = new JPanel(
                    new BorderLayout(5, 5));

            item.setBackground(
                    new Color(48, 29, 53));

            item.setBorder(
                    new CompoundBorder(
                            new LineBorder(
                                    new Color(100, 55, 95), 1),
                            new EmptyBorder(12, 13, 12, 13)));

            item.add(
                    createLabel(threadNames[i], 12, LIGHT_PINK),
                    BorderLayout.CENTER);

            threadStatus[i] = createLabel(
                    "WAITING", 11, MUTED);

            item.add(
                    threadStatus[i], BorderLayout.EAST);

            threadsGrid.add(item);
        }

        threadsCard.add(
                threadsGrid, BorderLayout.CENTER);

        // RESULTS CARD
        JPanel resultsCard = createCard();

        resultsCard.setLayout(
                new BorderLayout(10, 10));

        resultsCard.add(
                createLabel("03  |  SORTING RESULTS", 18, PINK),
                BorderLayout.NORTH);

        // CHART
        chartPanel = new JPanel() {

            @Override
            protected void paintComponent(Graphics graphics) {

                super.paintComponent(graphics);

                Graphics2D g = (Graphics2D) graphics.create();

                g.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);

                int w = getWidth();
                int h = getHeight();

                long max = 1;

                for (int value : chartNumbers) {
                    max = Math.max(
                            max, Math.abs((long) value));
                }

                int slot = Math.max(
                        1, (w - 40) / SIZE);

                int availableHeight = Math.max(
                        1, h - 48);

                for (int i = 0; i < SIZE; i++) {

                    int barHeight = (int) (Math.abs((long) chartNumbers[i])
                            * availableHeight / max
                            * chartProgress / 100.0);

                    int x = 20 + i * slot + 4;
                    int y = h - 28 - barHeight;
                    int barW = Math.max(2, slot - 9);

                    g.setColor(PINK);

                    g.fillRoundRect(
                            x, y, barW, barHeight, 12, 12);

                    g.setColor(LIGHT_PINK);

                    g.drawString(
                            String.valueOf(chartNumbers[i]),
                            x + 2, h - 8);
                }

                g.dispose();
            }
        };

        chartPanel.setBackground(
                new Color(25, 16, 31));

        chartPanel.setPreferredSize(
                new Dimension(100, 165));

        // COMPARISON COUNTERS
        JPanel stats = new JPanel(
                new GridLayout(1, 3, 8, 0));

        stats.setOpaque(false);

        insertionCounterLabel = createLabel(
                "INSERTION: 0", 12, LIGHT_PINK);

        bubbleCounterLabel = createLabel(
                "BUBBLE: 0", 12, LIGHT_PINK);

        totalCounterLabel = createLabel(
                "TOTAL: 0", 12, GREEN);

        stats.add(insertionCounterLabel);
        stats.add(bubbleCounterLabel);
        stats.add(totalCounterLabel);

        // RESULT TEXT
        resultArea = new JTextArea(10, 40);

        resultArea.setEditable(false);
        resultArea.setLineWrap(true);
        resultArea.setWrapStyleWord(true);

        resultArea.setFont(
                new Font("Consolas", Font.PLAIN, 14));

        resultArea.setForeground(LIGHT_PINK);
        resultArea.setBackground(new Color(25, 16, 31));

        resultArea.setBorder(
                new EmptyBorder(13, 13, 13, 13));

        resultArea.setText(
                "WELCOME TO SORTLAB\n\n"
                        + "Enter 8 integers and press START SORTING.");

        JScrollPane resultScroll = new JScrollPane(
                resultArea);

        resultScroll.setBorder(
                new LineBorder(new Color(120, 55, 105), 1));

        JPanel visual = new JPanel(
                new BorderLayout(8, 8));

        visual.setOpaque(false);

        visual.add(chartPanel, BorderLayout.NORTH);
        visual.add(stats, BorderLayout.CENTER);
        visual.add(resultScroll, BorderLayout.SOUTH);

        timerLabel = createLabel(
                "Execution time: --", 12, MUTED);

        finalStatus = createLabel(
                "STATUS: READY", 12, GREEN);

        JPanel footerStatus = new JPanel(
                new BorderLayout());

        footerStatus.setOpaque(false);

        footerStatus.add(
                timerLabel, BorderLayout.WEST);

        footerStatus.add(
                finalStatus, BorderLayout.EAST);

        resultsCard.add(
                visual, BorderLayout.CENTER);

        resultsCard.add(
                footerStatus, BorderLayout.SOUTH);

        content.add(inputCard);
        content.add(Box.createVerticalStrut(15));

        content.add(threadsCard);
        content.add(Box.createVerticalStrut(15));

        content.add(resultsCard);

        JScrollPane pageScroll = new JScrollPane(content);

        pageScroll.setBorder(null);
        pageScroll.setBackground(BG);

        pageScroll.getViewport().setBackground(BG);

        pageScroll.getVerticalScrollBar().setUnitIncrement(15);

        root.add(header, BorderLayout.NORTH);
        root.add(pageScroll, BorderLayout.CENTER);

        root.add(
                createLabel(
                        "SORTLAB  ©  MULTITHREADED SORTING PROJECT",
                        10, MUTED),
                BorderLayout.SOUTH);

        // BUTTON ACTIONS
        startButton.addActionListener(
                e -> startSorting());

        resetButton.addActionListener(
                e -> resetProgram());

        randomButton.addActionListener(
                e -> generateRandomData());

        frame.setContentPane(root);
        frame.setVisible(true);
    }

    // CARD DESIGN
    private static JPanel createCard() {

        JPanel panel = new JPanel();

        panel.setBackground(CARD);

        panel.setBorder(
                new CompoundBorder(
                        new LineBorder(
                                new Color(105, 50, 100), 1),
                        new EmptyBorder(16, 16, 16, 16)));

        return panel;
    }

    // LABEL DESIGN
    private static JLabel createLabel(
            String text, int size, Color color) {

        JLabel label = new JLabel(text);

        label.setFont(
                new Font("Arial", Font.BOLD, size));

        label.setForeground(color);

        return label;
    }

    // BUTTON DESIGN
    private static void styleButton(
            JButton button, Color color) {

        button.setFont(
                new Font("Arial", Font.BOLD, 12));

        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);

        button.setBorder(
                new EmptyBorder(11, 15, 11, 15));

        button.setCursor(
                new Cursor(Cursor.HAND_CURSOR));
    }

    // THREAD STATUS
    private static void setThreadStatus(
            int index, String status, Color color) {

        SwingUtilities.invokeLater(() -> {

            threadStatus[index].setText(status);
            threadStatus[index].setForeground(color);

        });
    }

    // ADD RESULT
    private static void appendResult(String message) {

        SwingUtilities.invokeLater(() -> {

            resultArea.append(message + "\n");

            resultArea.setCaretPosition(
                    resultArea.getDocument().getLength());

        });
    }

    // LIVE CHART UPDATE
    private static void updateLiveChart(
            int[] first, int[] second) {

        int[] snapshot = new int[SIZE];

        System.arraycopy(
                first, 0, snapshot, 0, 4);

        System.arraycopy(
                second, 0, snapshot, 4, 4);

        SwingUtilities.invokeLater(() -> {

            chartNumbers = snapshot;
            chartPanel.repaint();

        });
    }

    // RANDOM DATA
    private static void generateRandomData() {

        Random random = new Random();

        StringBuilder data = new StringBuilder();

        for (int i = 0; i < SIZE; i++) {

            data.append(random.nextInt(99) + 1);

            if (i < SIZE - 1) {
                data.append(", ");
            }
        }

        inputField.setText(data.toString());
    }

    // RESET
    private static void resetProgram() {

        inputField.setText(
                "12, 5, 9, 2, 15, 3, 8, 1");

        chartNumbers = new int[SIZE];
        chartProgress = 100;

        insertionCounterLabel.setText("INSERTION: 0");
        bubbleCounterLabel.setText("BUBBLE: 0");
        totalCounterLabel.setText("TOTAL: 0");

        timerLabel.setText("Execution time: --");

        finalStatus.setText("STATUS: READY");
        finalStatus.setForeground(GREEN);

        resultArea.setText(
                "WELCOME TO SORTLAB\n\n"
                        + "Ready for a new sorting experiment.");

        for (int i = 0; i < 6; i++) {
            setThreadStatus(i, "WAITING", MUTED);
        }

        chartPanel.repaint();
    }

    // START SORTING
    private static void startSorting() {

        String[] values = inputField.getText().split(",");

        if (values.length != SIZE) {

            JOptionPane.showMessageDialog(
                    null,
                    "Please enter exactly 8 integers.");

            return;
        }

        final int[] entered = new int[SIZE];

        try {

            for (int i = 0; i < SIZE; i++) {

                entered[i] = Integer.parseInt(
                        values[i].trim());
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    null,
                    "Please enter valid integers separated by commas.");

            return;
        }

        startButton.setEnabled(false);
        resetButton.setEnabled(false);
        randomButton.setEnabled(false);

        insertionCounterLabel.setText("INSERTION: 0");
        bubbleCounterLabel.setText("BUBBLE: 0");
        totalCounterLabel.setText("TOTAL: 0");

        chartNumbers = entered.clone();
        chartProgress = 0;

        chartPanel.repaint();

        javax.swing.Timer revealTimer = new javax.swing.Timer(20, e -> {

            chartProgress = Math.min(
                    100, chartProgress + 5);

            chartPanel.repaint();

            if (chartProgress == 100) {
                ((javax.swing.Timer) e.getSource()).stop();
            }
        });

        revealTimer.start();

        resultArea.setText(
                "SORTLAB IS STARTING...\n\n");

        timerLabel.setText(
                "Execution time: Running...");

        finalStatus.setText("STATUS: RUNNING");

        for (int i = 0; i < 6; i++) {
            setThreadStatus(i, "WAITING", MUTED);
        }

        Thread coordinator = new Thread(
                () -> runSorting(entered),
                "SortLab-Coordinator");

        coordinator.start();
    }

    // MAIN SORTING PROCESS
    private static void runSorting(int[] entered) {

        long startTime = System.nanoTime();

        try {

            int[] numbers = new int[SIZE];

            // THREAD 1: INPUT
            setThreadStatus(0, "RUNNING", PINK);

            Thread inputThread = new Thread(
                    () -> System.arraycopy(
                            entered, 0, numbers, 0, SIZE),
                    "Input-Thread");

            inputThread.start();
            inputThread.join();

            setThreadStatus(0, "COMPLETED", GREEN);

            appendResult("Input Thread: Completed");

            int[] firstHalf = new int[4];
            int[] secondHalf = new int[4];

            // THREAD 2: SPLIT
            setThreadStatus(1, "RUNNING", PINK);

            Thread splitThread = new Thread(() -> {

                for (int i = 0; i < 4; i++) {

                    firstHalf[i] = numbers[i];
                    secondHalf[i] = numbers[i + 4];

                }

            }, "Split-Thread");

            splitThread.start();
            splitThread.join();

            setThreadStatus(1, "COMPLETED", GREEN);

            appendResult("Split Thread: Completed");

            appendResult(
                    "First Half: "
                            + Arrays.toString(firstHalf));

            appendResult(
                    "Second Half: "
                            + Arrays.toString(secondHalf));

            final int[] insertionCount = { 0 };
            final int[] bubbleCount = { 0 };

            // THREAD 3: INSERTION SORT
            setThreadStatus(2, "RUNNING", PINK);

            Thread insertionThread = new Thread(() -> {

                for (int i = 1; i < firstHalf.length; i++) {

                    int key = firstHalf[i];
                    int j = i - 1;

                    while (j >= 0) {

                        insertionCount[0]++;

                        if (firstHalf[j] <= key) {
                            break;
                        }

                        firstHalf[j + 1] = firstHalf[j];

                        j--;

                        updateLiveChart(
                                firstHalf, secondHalf);

                        pauseBriefly();
                    }

                    firstHalf[j + 1] = key;

                    updateLiveChart(
                            firstHalf, secondHalf);
                }

            }, "Insertion-Sort-Thread");

            // THREAD 4: BUBBLE SORT
            setThreadStatus(3, "RUNNING", PINK);

            Thread bubbleThread = new Thread(() -> {

                for (int i = 0; i < secondHalf.length - 1; i++) {

                    for (int j = 0; j < secondHalf.length - 1 - i; j++) {

                        bubbleCount[0]++;

                        if (secondHalf[j] > secondHalf[j + 1]) {

                            int temp = secondHalf[j];

                            secondHalf[j] = secondHalf[j + 1];

                            secondHalf[j + 1] = temp;
                        }

                        updateLiveChart(
                                firstHalf, secondHalf);

                        pauseBriefly();
                    }
                }

            }, "Bubble-Sort-Thread");

            insertionThread.start();
            bubbleThread.start();

            insertionThread.join();
            bubbleThread.join();

            setThreadStatus(2, "COMPLETED", GREEN);
            setThreadStatus(3, "COMPLETED", GREEN);

            SwingUtilities.invokeLater(() -> {

                insertionCounterLabel.setText(
                        "INSERTION: " + insertionCount[0]);

                bubbleCounterLabel.setText(
                        "BUBBLE: " + bubbleCount[0]);

                totalCounterLabel.setText(
                        "TOTAL: "
                                + (insertionCount[0]
                                        + bubbleCount[0]));
            });

            appendResult("Sorting Threads: Completed");

            appendResult(
                    "Sorted First Half: "
                            + Arrays.toString(firstHalf));

            appendResult(
                    "Sorted Second Half: "
                            + Arrays.toString(secondHalf));

            // THREAD 5: MERGE
            int[] finalArray = new int[SIZE];

            setThreadStatus(4, "RUNNING", PINK);

            Thread mergeThread = new Thread(() -> {

                int i = 0;
                int j = 0;
                int k = 0;

                while (i < 4 && j < 4) {

                    if (firstHalf[i] <= secondHalf[j]) {

                        finalArray[k++] = firstHalf[i++];

                    } else {

                        finalArray[k++] = secondHalf[j++];
                    }
                }

                while (i < 4) {
                    finalArray[k++] = firstHalf[i++];
                }

                while (j < 4) {
                    finalArray[k++] = secondHalf[j++];
                }

            }, "Merge-Thread");

            mergeThread.start();
            mergeThread.join();

            setThreadStatus(4, "COMPLETED", GREEN);

            appendResult("Merge Thread: Completed");

            // THREAD 6: VERIFICATION
            setThreadStatus(5, "RUNNING", PINK);

            final boolean[] sorted = { true };

            Thread verificationThread = new Thread(() -> {

                for (int i = 0; i < finalArray.length - 1; i++) {

                    if (finalArray[i] > finalArray[i + 1]) {

                        sorted[0] = false;
                        break;
                    }
                }

            }, "Verification-Thread");

            verificationThread.start();
            verificationThread.join();

            setThreadStatus(5, "COMPLETED", GREEN);

            double elapsed = (System.nanoTime() - startTime) / 1_000_000.0;

            appendResult(
                    "\n========== FINAL RESULT ==========");

            appendResult(
                    "Original Array: "
                            + Arrays.toString(numbers));

            appendResult(
                    "Final Sorted Array: "
                            + Arrays.toString(finalArray));

            appendResult(
                    "Verification: "
                            + (sorted[0] ? "PASSED!" : "FAILED!"));

            appendResult(
                    String.format(
                            "Execution Time: %.3f ms",
                            elapsed));

            SwingUtilities.invokeLater(() -> {

                chartNumbers = finalArray.clone();
                chartPanel.repaint();

                timerLabel.setText(
                        String.format(
                                "Execution time: %.3f ms",
                                elapsed));

                finalStatus.setText(
                        sorted[0]
                                ? "STATUS: SUCCESS"
                                : "STATUS: FAILED");

                finalStatus.setForeground(
                        sorted[0] ? GREEN : PINK);
            });

        } catch (InterruptedException ex) {

            Thread.currentThread().interrupt();

            appendResult("Process interrupted.");

            SwingUtilities.invokeLater(() -> {

                finalStatus.setText(
                        "STATUS: INTERRUPTED");

                finalStatus.setForeground(PINK);
            });

        } finally {

            SwingUtilities.invokeLater(() -> {

                startButton.setEnabled(true);
                resetButton.setEnabled(true);
                randomButton.setEnabled(true);

            });
        }
    }

    // SHORT PAUSE FOR LIVE VISUALIZATION
    private static void pauseBriefly() {

        try {

            Thread.sleep(180);

        } catch (InterruptedException ex) {

            Thread.currentThread().interrupt();
        }
    }
}
