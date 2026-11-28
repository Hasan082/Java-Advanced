package org.example;

import io.github.cdimascio.dotenv.Dotenv;

import java.sql.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static final Dotenv env = Dotenv.configure().ignoreIfMissing().load();;
    private static final String DB_URL = env.get("DB_URL", "jdbc:postgresql://localhost:5432/jdbc_practice");
    private static final String DB_USER = env.get("DB_USER", "postgres");
    private static final String DB_PASSWORD = env.get("DB_PASSWORD", "");
    public static void main(String[] args) {

        System.out.println("Connecting to database..." + DB_URL);
        String createSql = """
                CREATE TABLE IF NOT EXISTS notes (
                    id SERIAL PRIMARY KEY,
                    title VARCHAR(120) NOT NULL
                )
                """;

        String insertSql = "INSERT INTO notes (title) VALUES (?);";
        String selectSql = "SELECT id, title FROM notes ORDER BY id DESC";

        try(Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)){
                try(Statement stmt = conn.createStatement()){
                    stmt.execute(createSql);
                }
                try (PreparedStatement pstmt = conn.prepareStatement(insertSql)){
                    pstmt.setString(1, "First JDBC Connection test");
                    int rows  = pstmt.executeUpdate();
                    System.out.println("Inserted " + rows + " rows into notes table");
                }
                try(PreparedStatement pstmt = conn.prepareStatement(selectSql);
                ResultSet rs = pstmt.executeQuery()){
                    while(rs.next()){
                        System.out.println(rs.getLong("id") + " -> " + rs.getString("title"));
                    }
                }

        } catch (SQLException e){
            System.out.println(e.getMessage());
            e.printStackTrace();
        }




    }
}