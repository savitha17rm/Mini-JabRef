package miniJabref;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;


public class DatabaseConnection {
    public static void main(String[] args) {
    	
        String url = "jdbc:postgresql://localhost:5432/mini_jabref";
        String user = "postgres";
        String password = "Savitha";

        try {
            Connection conn = DriverManager.getConnection(url, user, password);
            
            //search keyword
            String keyword = "AI"; // try different values
            
            String query = """
            		
            	           SELECT  DISTINCT e.id, e.title, e.year  
                           From entries e 
            		       JOIN entry_author ea ON e.id = ea.entry_id  
                           JOIN authors a ON ea.author_id = a.id
            		       WHERE LOWER(e.title) LIKE LOWER(?) OR LOWER(a.name) LIKE LOWER(?)
            		       """;
            PreparedStatement pstmt =conn.prepareStatement(query);
            // set same keyword for both title and author
            pstmt.setString(1,"%" + keyword + "%");
            pstmt.setString(2, "%" + keyword + "%");
            
            ResultSet rs = pstmt.executeQuery();
            
            System.out.println("Combined Search Results:");
//            Statement stmt = conn.createStatement();
            // INSERT DATA 
//            String insertQuery = "INSERT INTO entries (title,year) VALUES (?,?)";
//            
//            PreparedStatement pstmt = conn.prepareStatement(insertQuery);
//            pstmt.setString(1,"Machine Learning");
//            pstmt.setInt(2,2023);
            //stmt.executeUpdate(insertQuery);
             
            //System.out.println("Data inserted successfully!");
            
//            pstmt.executeUpdate();
            boolean hasResults = false;
            
            while(rs.next()) {
            	hasResults = true;
            	System.out.println(
            			rs.getInt("id") + " | " +
            			rs.getString("title") + " | " +
            			rs.getInt("year")
            			);
            }
            if(!hasResults) {
            	System.out.println("No results found!");
            }
            
            
            
            conn.close();
            
        } catch (Exception e) {
            
            e.printStackTrace();
        }
    }
}