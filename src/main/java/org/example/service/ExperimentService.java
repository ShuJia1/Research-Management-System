package org.example.service;

import org.example.entity.Experiment;
import org.example.mapper.ExperimentMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExperimentService {

    @Autowired
    private ExperimentMapper experimentMapper;

    public int addExperiment(Experiment experiment) {
        return experimentMapper.insertExperiment(experiment);
    }
    public List<Experiment> getAllExperiments() {
        return experimentMapper.findAllExperiments();
    }
    public int updateExperimentStatus(Integer id, String status) {
        return experimentMapper.updateExperimentStatus(id, status);
    }
    public int deleteExperiment(Integer id) {
        return experimentMapper.deleteExperiment(id);
    }

}