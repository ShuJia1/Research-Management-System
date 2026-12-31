
package org.example.repository;

import org.example.entity.Metric;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class MetricRepository {

    private final JdbcTemplate jdbcTemplate;

    public MetricRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Metric> metricRowMapper = (rs, rowNum) -> {
        Metric metric = new Metric();

        metric.setId(rs.getInt("id"));
        metric.setExperimentId(rs.getInt("experiment_id"));
        metric.setMetricName(rs.getString("metric_name"));
        metric.setMetricValue(rs.getDouble("metric_value"));

        if (rs.getTimestamp("created_at") != null) {
            metric.setCreatedAt(
                    rs.getTimestamp("created_at").toLocalDateTime()
            );
        }

        return metric;
    };

    // 查询所有指标记录
    public List<Metric> findAll() {
        String sql = """
            SELECT * FROM metric
            ORDER BY created_at DESC
            """;

        return jdbcTemplate.query(sql, metricRowMapper);
    }

    // 新增指标记录
    public int save(Metric metric) {
        String sql = """
            INSERT INTO metric
            (experiment_id, metric_name, metric_value)
            VALUES (?, ?, ?)
            """;

        return jdbcTemplate.update(
                sql,
                metric.getExperimentId(),
                metric.getMetricName(),
                metric.getMetricValue()
        );
    }

    // 删除指标记录
    public int delete(Integer id) {
        String sql = "DELETE FROM metric WHERE id = ?";
        return jdbcTemplate.update(sql, id);
    }
}
