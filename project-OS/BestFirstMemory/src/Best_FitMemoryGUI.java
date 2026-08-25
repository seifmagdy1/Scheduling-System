import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Arrays;

public class Best_FitMemoryGUI extends JFrame {
    private JTextField blockField, processField;
    private JTextArea outputArea;

    public Best_FitMemoryGUI() {
        setTitle("Best Fit Memory Allocation");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        
        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 5, 5));
        inputPanel.add(new JLabel("memory Blocks:"));
        blockField = new JTextField();
        inputPanel.add(blockField);

        inputPanel.add(new JLabel("processes:"));
        processField = new JTextField();
        inputPanel.add(processField);

        JButton allocateButton = new JButton("allocate Memory");
        inputPanel.add(allocateButton);

        add(inputPanel, BorderLayout.NORTH);

        
        outputArea = new JTextArea();
        outputArea.setEditable(false);
        add(new JScrollPane(outputArea), BorderLayout.CENTER);

        
        allocateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                runBestFit();
            }
        });

        setVisible(true);
    }

    
    private int[] parseInput(String input) {
        return Arrays.stream(input.split(","))
                     .map(String::trim)
                     .mapToInt(Integer::parseInt)
                     .toArray();
    }

    private void runBestFit() {
        try {
            int[] blockSizes = parseInput(blockField.getText());
            int[] originalBlockSizes = blockSizes.clone();
            int[] processSizes = parseInput(processField.getText());

            int[] allocation = new int[processSizes.length];
            Arrays.fill(allocation, -1);

          
            for (int i = 0; i < processSizes.length; i++) {
                int bestIdx = -1;
                for (int j = 0; j < blockSizes.length; j++) {
                    if (blockSizes[j] >= processSizes[i]) {
                        if (bestIdx == -1 || blockSizes[j] < blockSizes[bestIdx]) {
                            bestIdx = j;
                        }
                    }
                }

                if (bestIdx != -1) {
                    allocation[i] = bestIdx;
                    blockSizes[bestIdx] -= processSizes[i];
                }
            }

           
            StringBuilder result = new StringBuilder();
            result.append("Process No.\tProcess Size\tBlock Size\n");
            result.append("---------------------------------------------\n");

            for (int i = 0; i < processSizes.length; i++) {
                result.append((i + 1)).append("\t\t").append(processSizes[i]).append("\t\t");
                if (allocation[i] != -1) {
                    result.append(originalBlockSizes[allocation[i]]).append("\n");
                } else {
                    result.append("Not Allocated \n");
                }
            }

            outputArea.setText(result.toString());

        } catch (Exception ex) {
            outputArea.setText("Error: Please enter valid numbers separated by commas.");
        }
    }

    public static void main(String[] args) {
        new Best_FitMemoryGUI();
    }
}
