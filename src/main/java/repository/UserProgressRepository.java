package repository;

import database.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserProgressRepository {

    private final Connection connection;

    public UserProgressRepository() {
        connection = DBConnection.getConnection();
    }

    public boolean addProblem(int userId, int problemId) {

        String sql = """
                INSERT INTO user_progress(user_id, problem_id)
                VALUES(?,?)
                """;

        try {

            PreparedStatement ps = connection.prepareStatement(sql);

            ps.setInt(1, userId);
            ps.setInt(2, problemId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            System.out.println("Problem already added!");

            return false;
        }
    }
    public void showMyProblems(int userId) {

        String sql = """
            SELECT l.platform,
                   l.problem_no,
                   l.title,
                   l.difficulty,
                   l.topic,
                   up.status,
                   up.date_solved

            FROM user_progress up

            JOIN library l
            ON up.problem_id=l.problem_id

            WHERE up.user_id=?

            ORDER BY l.platform,l.problem_no;
            """;

        try {

            PreparedStatement ps =
                    connection.prepareStatement(sql);

            ps.setInt(1,userId);

            ResultSet rs =
                    ps.executeQuery();

            System.out.println();

            System.out.println("=============== MY PROBLEMS ===============");

            System.out.printf(
                    "%-12s %-10s %-35s %-10s %-18s %-12s\n",
                    "Platform",
                    "No",
                    "Title",
                    "Difficulty",
                    "Topic",
                    "Status");

            System.out.println("--------------------------------------------------------------------------------------------------------------------------------");

            while(rs.next()){

                System.out.printf(
                        "%-12s %-10s %-35s %-10s %-18s %-12s\n",

                        rs.getString("platform"),

                        rs.getString("problem_no"),

                        rs.getString("title"),

                        rs.getString("difficulty"),

                        rs.getString("topic"),

                        rs.getString("status")
                );

            }

        }

        catch(Exception e){

            e.printStackTrace();

        }

    }
    public boolean markSolved(int userId,String problemNo){

        String sql="""

UPDATE user_progress up

JOIN library l

ON up.problem_id=l.problem_id

SET up.status='Solved',

up.date_solved=CURDATE()

WHERE up.user_id=?

AND l.problem_no=?;

""";

        try{

            PreparedStatement ps=
                    connection.prepareStatement(sql);

            ps.setInt(1,userId);

            ps.setString(2,problemNo);

            return ps.executeUpdate()>0;

        }

        catch(Exception e){

            e.printStackTrace();

        }

        return false;

    }
    public void showStatistics(int userId) {

        try {

            // Total Added
            String totalSql = """
                SELECT COUNT(*) AS total
                FROM user_progress
                WHERE user_id = ?
                """;

            PreparedStatement totalPs = connection.prepareStatement(totalSql);
            totalPs.setInt(1, userId);

            ResultSet totalRs = totalPs.executeQuery();
            totalRs.next();

            int totalProblems = totalRs.getInt("total");



            // Solved
            String solvedSql = """
                SELECT COUNT(*) AS solved
                FROM user_progress
                WHERE user_id = ?
                AND status='Solved'
                """;

            PreparedStatement solvedPs = connection.prepareStatement(solvedSql);
            solvedPs.setInt(1, userId);

            ResultSet solvedRs = solvedPs.executeQuery();
            solvedRs.next();

            int solvedProblems = solvedRs.getInt("solved");



            int unsolvedProblems = totalProblems - solvedProblems;



            // Difficulty Wise

            String difficultySql = """
                SELECT l.difficulty,
                       COUNT(*) AS total

                FROM user_progress up

                JOIN library l
                ON up.problem_id=l.problem_id

                WHERE up.user_id=?
                AND up.status='Solved'

                GROUP BY l.difficulty

                ORDER BY FIELD(l.difficulty,'Easy','Medium','Hard')
                """;

            PreparedStatement difficultyPs =
                    connection.prepareStatement(difficultySql);

            difficultyPs.setInt(1, userId);

            ResultSet difficultyRs =
                    difficultyPs.executeQuery();



            System.out.println();
            System.out.println("========== CODEQUEST STATISTICS ==========");
            System.out.println();

            System.out.println("Total Problems Added : " + totalProblems);
            System.out.println("Solved Problems      : " + solvedProblems);
            System.out.println("Unsolved Problems    : " + unsolvedProblems);

            System.out.println();
            System.out.println("Solved By Difficulty");
            System.out.println("--------------------");

            while (difficultyRs.next()) {

                System.out.printf(
                        "%-8s : %d%n",
                        difficultyRs.getString("difficulty"),
                        difficultyRs.getInt("total"));

            }

            System.out.println();
            System.out.println("==========================================");

        }

        catch (Exception e) {

            e.printStackTrace();

        }

    }
    public String checkProblemStatus(int userId, int problemId) {

        String sql = """
            SELECT status
            FROM user_progress
            WHERE user_id = ?
            AND problem_id = ?
            """;

        try {

            PreparedStatement ps =
                    connection.prepareStatement(sql);

            ps.setInt(1, userId);
            ps.setInt(2, problemId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return rs.getString("status");

            }

        }

        catch (Exception e) {

            e.printStackTrace();

        }

        return null;

    }

}