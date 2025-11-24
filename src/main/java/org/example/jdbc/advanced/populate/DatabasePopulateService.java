package org.example.jdbc.advanced.populate;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Arrays;
import org.example.jdbc.advanced.config.Database;
import org.example.jdbc.advanced.populate.data.Client;
import org.example.jdbc.advanced.populate.data.Project;
import org.example.jdbc.advanced.populate.data.ProjectWorker;
import org.example.jdbc.advanced.populate.data.Worker;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Class for DB population.
 */
public class DatabasePopulateService {
    private static final Logger LOGGER = LoggerFactory.getLogger(DatabasePopulateService.class);

    /**
     * Main method for DB population.
     *
     * @param args - args
     */
    public static void main(String[] args) {
        DatabasePopulateService populateService = new DatabasePopulateService();
        LOGGER.info("Worker table population successful! {} rows affected", populateService.populateWorker());
        LOGGER.info("Client table population successful! {} rows affected", populateService.populateClient());
        LOGGER.info("Project table population successful! {} rows affected", populateService.populateProject());
        LOGGER.info("Project_Worker table population successful! {} rows affected",
                populateService.populateProjectWorker());
    }

    /**
     * Populate worker table using PreparedStatement and Batch Update.
     *
     * @return - affected rows count.
     */
    public int populateWorker() {
        int result = 0;
        try {
            Connection connection = Database.getInstance().getConnection();
            String sql = "INSERT INTO WORKER (ID, NAME, BIRTHDAY, LEVEL, SALARY) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement statement = connection.prepareStatement(sql);

            for (Worker worker : Worker.values()) {
                statement.setInt(1, worker.getId());
                statement.setString(2, worker.getName());
                statement.setDate(3, Date.valueOf(worker.getBirthday()));
                statement.setString(4, worker.getLevel());
                statement.setInt(5, worker.getSalary());
                statement.addBatch();
            }

            int[] rows = statement.executeBatch();
            result = Arrays.stream(rows).sum();
        } catch (SQLException e) {
            LOGGER.error(e.getMessage());
        }
        return result;
    }

    /**
     * Populate client table using PreparedStatement and Batch Update.
     *
     * @return - affected rows count.
     */
    public int populateClient() {
        int result = 0;
        try {
            Connection connection = Database.getInstance().getConnection();
            String sql = "INSERT INTO CLIENT (ID, NAME) VALUES (?, ?)";
            PreparedStatement statement = connection.prepareStatement(sql);

            for (Client client : Client.values()) {
                statement.setInt(1, client.getId());
                statement.setString(2, client.getName());
                statement.addBatch();
            }

            int[] rows = statement.executeBatch();
            result = Arrays.stream(rows).sum();
        } catch (SQLException e) {
            LOGGER.error(e.getMessage());
        }
        return result;
    }

    /**
     * Populate project table using PreparedStatement and Batch Update.
     *
     * @return - affected rows count.
     */
    public int populateProject() {
        int result = 0;
        try {
            Connection connection = Database.getInstance().getConnection();
            String sql = "INSERT INTO PROJECT (ID, NAME, CLIENT_ID, START_DATE, FINISH_DATE) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement statement = connection.prepareStatement(sql);

            for (Project project : Project.values()) {
                statement.setInt(1, project.getId());
                statement.setString(2, project.getName());
                statement.setInt(3, project.getClientId());
                statement.setDate(4, Date.valueOf(project.getStartDate()));
                statement.setDate(5, Date.valueOf(project.getFinishDate()));
                statement.addBatch();
            }

            int[] rows = statement.executeBatch();
            result = Arrays.stream(rows).sum();
        } catch (SQLException e) {
            LOGGER.error(e.getMessage());
        }
        return result;
    }

    /**
     * Populate project_worker table using PreparedStatement and Batch Update.
     *
     * @return - affected rows count.
     */
    public int populateProjectWorker() {
        int result = 0;
        try {
            Connection connection = Database.getInstance().getConnection();
            String sql = "INSERT INTO PROJECT_WORKER (PROJECT_ID, WORKER_ID) VALUES (?, ?)";
            PreparedStatement statement = connection.prepareStatement(sql);

            for (ProjectWorker projectWorker : ProjectWorker.values()) {
                statement.setInt(1, projectWorker.getProjectId());
                statement.setInt(2, projectWorker.getWorkerId());
                statement.addBatch();
            }

            int[] rows = statement.executeBatch();
            result = Arrays.stream(rows).sum();
        } catch (SQLException e) {
            LOGGER.error(e.getMessage());
        }
        return result;
    }

}
