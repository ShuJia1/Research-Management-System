
package org.example.controller;

import org.example.entity.Experiment;
import org.example.service.ExperimentService;
import org.example.common.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/experiments")
public class ExperimentController {

    @Autowired
    private ExperimentService experimentService;

    // 新增实验
    @PostMapping
    public Result<String> addExperiment(@RequestBody Experiment experiment) {

        int result = experimentService.addExperiment(experiment);

        if (result > 0) {
            return Result.success(
                    "实验记录新增成功，ID：" + experiment.getId()
            );
        } else {
            return Result.error("实验记录新增失败");
        }
    }

    // 查询所有实验
    @GetMapping
    public Result<List<Experiment>> getAllExperiments() {
        return Result.success(
                experimentService.getAllExperiments()
        );
    }

    // 修改实验状态
    @PutMapping("/{id}/status")
    public Result<String> updateExperimentStatus(
            @PathVariable Integer id,
            @RequestBody Experiment experiment) {

        int result = experimentService.updateExperimentStatus(
                id, experiment.getStatus()
        );

        if (result > 0) {
            return Result.success("实验状态修改成功");
        } else {
            return Result.error("实验状态修改失败，记录不存在或没有发生变化");
        }
    }

    // 删除实验
    @DeleteMapping("/{id}")
    public Result<String> deleteExperiment(@PathVariable Integer id) {

        int result = experimentService.deleteExperiment(id);

        if (result > 0) {
            return Result.success("实验记录删除成功");
        } else {
            return Result.error("实验记录删除失败，记录不存在");
        }
    }
}
