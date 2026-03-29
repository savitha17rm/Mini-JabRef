package miniJabref;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class SearchUI {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Mini JabRef Search");
        frame.setSize(500, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTextField searchField = new JTextField(20);
        JButton searchButton = new JButton("Search");
        JTextArea resultArea = new JTextArea(15, 40);

        resultArea.setEditable(false);

        JPanel panel = new JPanel();
        
     // 🎨 Colors
        Color bgColor = new Color(30, 30, 30);
        Color panelColor = new Color(50, 50, 50);
        Color buttonColor = new Color(70, 130, 180);

        // Frame background
        frame.getContentPane().setBackground(bgColor);

        // Panel color
        panel.setBackground(panelColor);

        // Text field
        searchField.setBackground(Color.WHITE);
        searchField.setForeground(Color.BLACK);

        // Button styling
        searchButton.setBackground(buttonColor);
        searchButton.setForeground(Color.WHITE);
        searchButton.setFocusPainted(false);

        // Result area
        resultArea.setBackground(new Color(20, 20, 20));
        resultArea.setForeground(Color.GREEN);
        resultArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        
        JLabel label = new JLabel("Enter keyword: ");
        label.setBackground(Color.WHITE);
        panel.add(label);
        panel.add(searchField);
        panel.add(searchButton);

        frame.add(panel, BorderLayout.NORTH);
        frame.add(new JScrollPane(resultArea), BorderLayout.CENTER);

        // Button Click Action
        searchButton.addActionListener(e -> {

            String keyword = searchField.getText();

            String url = "jdbc:postgresql://localhost:5432/mini_jabref";
            String user = "postgres";
            String password = "Savitha";

            try {
                Connection conn = DriverManager.getConnection(url, user, password);

                String query = """
                    SELECT DISTINCT e.id, e.title, e.year
                    FROM entries e
                    JOIN entry_author ea ON e.id = ea.entry_id
                    JOIN authors a ON ea.author_id = a.id
                    WHERE e.title LIKE ? OR a.name LIKE ?
                    """;

                PreparedStatement pstmt = conn.prepareStatement(query);
                pstmt.setString(1, "%" + keyword + "%");
                pstmt.setString(2, "%" + keyword + "%");

                ResultSet rs = pstmt.executeQuery();

                resultArea.setText(""); // clear previous results

                boolean hasResults = false;

                while (rs.next()) {
                    hasResults = true;

                    resultArea.append(
                        rs.getInt("id") + " | " +
                        rs.getString("title") + " | " +
                        rs.getInt("year") + "\n"
                    );
                }

                if (!hasResults) {
                    resultArea.setText("No results found!");
                }

                conn.close();

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        frame.setVisible(true);
    }
}