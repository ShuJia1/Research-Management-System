package org.example.controller;

import java.util.List;

import org.example.common.Result;
import org.example.entity.Dataset;
import org.example.repository.DatasetRepository;
import org.springframework.web.bind.annotation.*;

// 如果 Result 不在当前包，需要导入 Result 对应的包

@RestController
@RequestMapping("/datasets")
public class DatasetController {

    private final DatasetRepository datasetRepository;

    public DatasetController(DatasetRepository datasetRepository) {
        this.datasetRepository = datasetRepository;
    }

    // 查询数据集列表
    @GetMapping
    public Result<List<Dataset>> getAll() {
        return Result.success(datasetRepository.findAll());
    }

    // 新增数据集
    @PostMapping
    public Result<String> create(@RequestBody Dataset dataset) {

        int rows = datasetRepository.save(dataset);

        if (rows > 0) {
            return Result.success("新增成功");
        }

        return Result.error("新增失败");
    }
}