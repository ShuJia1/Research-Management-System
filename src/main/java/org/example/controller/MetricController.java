
package org.example.controller;

import org.example.common.Result;
import org.example.entity.Metric;
import org.example.repository.MetricRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/metrics")
public class MetricController {

    private final MetricRepository metricRepository;

    public MetricController(MetricRepository metricRepository) {
        this.metricRepository = metricRepository;
    }

    // 查询所有指标记录
    @GetMapping
    public Result<List<Metric>> getAll() {
        return Result.success(metricRepository.findAll());
    }

    // 新增指标记录
    @PostMapping
    public Result<String> create(@RequestBody Metric metric) {

        int rows = metricRepository.save(metric);

        if (rows > 0) {
            return Result.success("新增成功");
        }

        return Result.error("新增失败");
    }

    // 删除指标记录
    @DeleteMapping("/{id}")
    public Result<String> delete(@PathVariable Integer id) {

        int rows = metricRepository.delete(id);

        if (rows > 0) {
            return Result.success("删除成功");
        }

        return Result.error("删除失败");
    }
}
