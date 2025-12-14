import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

public class DataStreamsFrame extends JFrame {

    private JTextArea originalTA;
    private JTextArea filteredTA;
    private JTextField searchTF;

    private Path loadedFilePath;

    public DataStreamsFrame() {
        setTitle("Java Data Streams");
        setSize(1000, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        originalTA = new JTextArea();
        originalTA.setEditable(false);

        filteredTA = new JTextArea();
        filteredTA.setEditable(false);

        JScrollPane leftScroll = new JScrollPane(originalTA);
        JScrollPane rightScroll = new JScrollPane(filteredTA);
        JPanel textPanel = new JPanel(new GridLayout(1, 2));
        textPanel.add(leftScroll);
        textPanel.add(rightScroll);

        add(textPanel, BorderLayout.CENTER);

        searchTF = new JTextField(20);

        JButton loadButton = new JButton("Load File");
        JButton searchButton = new JButton("Search");
        JButton quitButton = new JButton("Quit");

        JPanel controlPanel = new JPanel();
        controlPanel.add(new JLabel("Search String:"));
        controlPanel.add(searchTF);
        controlPanel.add(loadButton);
        controlPanel.add(searchButton);
        controlPanel.add(quitButton);
        add(controlPanel, BorderLayout.SOUTH);

        loadButton.addActionListener(this::loadFile);
        searchButton.addActionListener(this::searchFile);
        quitButton.addActionListener(e -> System.exit(0));
        setVisible(true);
    }

    private void loadFile(ActionEvent e) {
        JFileChooser chooser = new JFileChooser();
        int result = chooser.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {
            loadedFilePath = chooser.getSelectedFile().toPath();
            originalTA.setText("");
            filteredTA.setText("");
            try {
                List<String> lines = Files.readAllLines(loadedFilePath);
                lines.forEach(line -> originalTA.append(line + "\n"));
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this,"Error loading file:\n" + ex.getMessage(),"File Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void searchFile(ActionEvent e) {
        String searchText = searchTF.getText();

        if (searchText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a search string.",
                    "Missing Search Text", JOptionPane.WARNING_MESSAGE);
            return;
        }

        filteredTA.setText("");
        try (Stream<String> lines = Files.lines(loadedFilePath)) {lines.filter(line -> line.contains(searchText))
                .forEach(line -> filteredTA.append(line + "\n"));
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error searching file:\n" + ex.getMessage(),
                    "Search Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
