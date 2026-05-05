package in.ashokit.app.service;

import in.ashokit.app.entity.Plan;
import in.ashokit.app.repository.PlanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlanService {
    @Autowired
    PlanRepository planRepository;

    public List<Plan> findAll() {
        return planRepository.findAll();
    }

    public Plan findById(String id) {
        return planRepository.findById(id).orElse(null);
    }
}
