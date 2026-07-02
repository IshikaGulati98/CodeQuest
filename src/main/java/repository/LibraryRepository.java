package repository;

import database.DBConnection;
import model.Problem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LibraryRepository {

    private final Connection connection;

    public LibraryRepository() {
        connection = DBConnection.getConnection();
    }

    public Problem findProblem(String platform, String title) {

        String sql = """
                SELECT *
                FROM library
                WHERE LOWER(platform) = LOWER(?)
                AND LOWER(title) LIKE LOWER(CONCAT('%', ?, '%'))
                """;

        try {

            PreparedStatement ps = connection.prepareStatement(sql);

            ps.setString(1, platform);
            ps.setString(2, title);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Problem problem = new Problem();

                problem.setProblemId(rs.getInt("problem_id"));
                problem.setPlatform(rs.getString("platform"));
                problem.setProblemNo(rs.getInt("problem_no"));
                problem.setTitle(rs.getString("title"));
                problem.setDifficulty(rs.getString("difficulty"));
                problem.setTopic(rs.getString("topic"));

                return problem;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}