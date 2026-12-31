
package org.example.mapper;

import org.example.entity.Experiment;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Options;
import java.util.List;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Delete;

@Mapper
public interface ExperimentMapper {

    @Insert("""
        INSERT INTO experiment
        (dataset_id, method, experiment_name, status, config)
        VALUES
        (#{datasetId}, #{method}, #{experimentName},
         #{status}, #{config})
        """)
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insertExperiment(Experiment experiment);

    @Select("""
    SELECT *
    FROM experiment
    """)
    List<Experiment> findAllExperiments();

    @Update("""
    UPDATE experiment
    SET status = #{status}
    WHERE id = #{id}
    """)
    int updateExperimentStatus(
            @Param("id") Integer id,
            @Param("status") String status
    );
    @Delete("""
    DELETE FROM experiment
    WHERE id = #{id}
    """)
    int deleteExperiment(Integer id);
}

