package org.example.repository;
import java.util.List;

import org.example.entity.Dataset;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class DatasetRepository {

    private final JdbcTemplate jdbcTemplate;

    public DatasetRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Dataset> findAll() {

        String sql = "SELECT * FROM dataset";

        return jdbcTemplate.query(sql, (rs, rowNum) -> {

            Dataset dataset = new Dataset();

            dataset.setId(rs.getInt("id"));
            dataset.setDatasetName(rs.getString("dataset_name"));
            dataset.setTaskType(rs.getString("task_type"));
            dataset.setImageCount(rs.getInt("image_count"));
            dataset.setDescription(rs.getString("description"));

            return dataset;
        });
    }


    public int save(Dataset dataset) {

        String sql = "INSERT INTO dataset " +
                "(dataset_name, task_type, image_count, description) " +
                "VALUES (?, ?, ?, ?)";

        return jdbcTemplate.update(
                sql,
                dataset.getDatasetName(),
                dataset.getTaskType(),
                dataset.getImageCount(),
                dataset.getDescription()
        );
    }

}

