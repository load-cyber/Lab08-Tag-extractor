import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.File;
import java.util.Map;
import java.util.Set;

public class TagExtractor extends JFrame {

    private JTextArea textArea;
    private JLabel fileLabel;

    public TagExtractor() {
        setTitle("Tag/Keyword Extractor");
        setSize(600, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setupUI();
    }

    private void setupUI() {
        JButton loadTextButton = new JButton("Load Text File");
        JButton loadStopButton = new JButton("Load Stop Words");
        JButton saveButton = new JButton("Save Output");

        textArea = new JTextArea();
        textArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textArea);
        fileLabel = new JLabel("No file selected");

        JPanel topPanel = new JPanel();
        topPanel.add(loadTextButton);
        topPanel.add(loadStopButton);
        topPanel.add(saveButton);

        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(fileLabel, BorderLayout.SOUTH);

        final File[] textFile = new File[1];
        final File[] stopWordsFile = new File[1];

        loadTextButton.addActionListener((ActionEvent e) -> {
            textFile[0] = chooseFile("Select Text File");
            if (textFile[0] != null) {
                fileLabel.setText("Text File: " + textFile[0].getName());
            }
        });

        loadStopButton.addActionListener((ActionEvent e) -> {
            stopWordsFile[0] = chooseFile("Select Stop Words File");
            if (stopWordsFile[0] != null && textFile[0] != null) {
                try {
                    Set<String> stopWords = FileUtils.loadStopWords(stopWordsFile[0]);
                    String content = FileUtils.readFileContent(textFile[0]);
                    Map<String, Integer> tags = TagProcessor.extractTags(content, stopWords);
                    textArea.setText(TagProcessor.formatMap(tags));
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
                }
            }
        });

        saveButton.addActionListener((ActionEvent e) -> {
            JFileChooser chooser = new JFileChooser();
            int returnVal = chooser.showSaveDialog(this);
            if (returnVal == JFileChooser.APPROVE_OPTION) {
                try {
                    FileUtils.saveTagsToFile(chooser.getSelectedFile(), textArea.getText());
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
                }
            }
        });
    }

    private File chooseFile(String dialogTitle) {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle(dialogTitle);
        int returnVal = chooser.showOpenDialog(this);
        if (returnVal == JFileChooser.APPROVE_OPTION) {
            return chooser.getSelectedFile();
        }
        return null;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TagExtractor().setVisible(true));
    }
}
