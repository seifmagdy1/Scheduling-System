import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Arrays;
import java.util.LinkedList;

public class Second_ChanceTableGUI extends JFrame {
    private JTextField pageField, frameField;
    private JTable table;
    private DefaultTableModel tableModel;
    private JLabel faultsLabel;

    public Second_ChanceTableGUI() {
        setTitle("Second Chance Page Replacement");
        setSize(800, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        
        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new GridLayout(3, 2, 5, 5));

        inputPanel.add(new JLabel("Page Reference String :"));
        pageField = new JTextField();
        inputPanel.add(pageField);

        inputPanel.add(new JLabel("Number of Frames:"));
        frameField = new JTextField();
        inputPanel.add(frameField);

        JButton runButton = new JButton("Run Algorithm");
        inputPanel.add(runButton);

        add(inputPanel, BorderLayout.NORTH);

        
        tableModel = new DefaultTableModel();
        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        
        faultsLabel = new JLabel("Total Page Faults: 0", SwingConstants.CENTER);
        add(faultsLabel, BorderLayout.SOUTH);

        
        runButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                runSecondChance();
            }
        });

        setVisible(true);
    }

    private void runSecondChance() {
        try {
           
            int[] pages = parseInput(pageField.getText());
            int numFrames = Integer.parseInt(frameField.getText());

            
            Object[][] tableData = new Object[numFrames + 2][pages.length + 1];
            int pageFaults = secondChance(pages, numFrames, tableData);

            
            String[] columnNames = new String[pages.length + 1];
            columnNames[0] = "p/F";
            for (int i = 0; i < pages.length; i++) {
                columnNames[i + 1] = String.valueOf(pages[i]);
            }

            
            for (int i = 0; i < numFrames; i++) {
                tableData[i][0] = "F" + (i + 1);
            }
            tableData[numFrames][0] = "H/F";
            tableModel.setDataVector(tableData, columnNames);

            
            faultsLabel.setText("Total Page Faults: " + pageFaults);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: Please enter valid input.");
        }
    }

    private int[] parseInput(String input) {
        String[] tokens = input.split(",");
        int[] pages = new int[tokens.length];
        for (int i = 0; i < tokens.length; i++) {
            pages[i] = Integer.parseInt(tokens[i].trim());
        }
        return pages;
    }

    private int secondChance(int[] pages, int frames, Object[][] tableData) {
        int pageFaults = 0;
        LinkedList<Integer> queue = new LinkedList<>();
        int[] referenceBits = new int[frames];
        int pointer = 0;

        for (int col = 0; col < pages.length; col++) {
            int page = pages[col];

          
            if (queue.contains(page)) {
                
                referenceBits[queue.indexOf(page)] = 1;
                tableData[frames][col + 1] = "H";
            } else {
                
                pageFaults++;
                tableData[frames][col + 1] = "F";

                if (queue.size() < frames) {
                    queue.add(page);
                    referenceBits[queue.size() - 1] = 0;
                } else {
                    
                    while (true) {
                        if (referenceBits[pointer] == 0) {
                            queue.set(pointer, page);
                            referenceBits[pointer] = 0;
                            break;
                        } else {
                            referenceBits[pointer] = 0;
                            pointer = (pointer + 1) % frames;
                        }
                    }
                }
            }

            
            for (int i = 0; i < frames; i++) {
                if (i < queue.size()) {
                    tableData[i][col + 1] = queue.get(i);
                } else {
                    tableData[i][col + 1] = "";
                }
            }
        }
        return pageFaults;
    }

    public static void main(String[] args) {
        new Second_ChanceTableGUI();
    }
}
