package jdbc;

import java.sql.*;

/**
 * Statements, transactions, ResultSet and metadata, using an in-memory SQLite database.
 * Needs the sqlite-jdbc driver: java -cp "sqlite-jdbc.jar" jdbc/RaghulJdbc.java
 */
public class RaghulJdbc {
    static void addBook(Connection db, String title, int copies) throws SQLException {
        try (PreparedStatement insert = db.prepareStatement("INSERT INTO books(title, copies) VALUES (?, ?)")) {
            insert.setString(1, title);
            insert.setInt(2, copies);
            insert.executeUpdate();
        }
    }

    public static void main(String[] args) throws SQLException {
        try (Connection db = DriverManager.getConnection("jdbc:sqlite::memory:"); Statement sql = db.createStatement()) {
            System.out.println("driver: " + db.getMetaData().getDriverName());
            sql.execute("CREATE TABLE books(id INTEGER PRIMARY KEY, title TEXT UNIQUE, copies INTEGER)");

            db.setAutoCommit(false);
            addBook(db, "Monsoon Maths", 4);
            addBook(db, "Circuit Tales", 2);
            db.commit();
            try {
                addBook(db, "Half Saved", 1);
                addBook(db, "Circuit Tales", 9); // breaks UNIQUE
                db.commit();
            } catch (SQLException e) {
                db.rollback(); // "Half Saved" disappears too
                System.out.println("rolled back");
            }
            db.setAutoCommit(true);

            try (ResultSet rows = sql.executeQuery("SELECT title, copies FROM books ORDER BY title")) {
                System.out.println("columns: " + rows.getMetaData().getColumnCount());
                while (rows.next()) System.out.println(rows.getString("title") + " x" + rows.getInt("copies"));
            }
        }
    }
}
