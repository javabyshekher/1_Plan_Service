package in.ashokit.app.controller;

import in.ashokit.app.entity.Plan;
import in.ashokit.app.service.PlanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(value = "/api/v1")
@RefreshScope
public class PlanRestController {
    @Autowired
    PlanService planService;

    @Value("${message:Hello}")
    private String message;

    @GetMapping( value = "/msg")
    public String getMessage() {
        return message;
    }

    @GetMapping(value = "/plans", produces = "application/json")
    public ResponseEntity<List<Plan>> fetchPlans() {
        List<Plan> plans = planService.findAll();
        return ResponseEntity.ok(plans);
    }

    @GetMapping(value = "/plans/{id}", produces = "application/json")
    public ResponseEntity<Plan> fetchPlan(@PathVariable String id) {
        Plan plan = planService.findById(id);
        if (plan != null)
            return ResponseEntity.ok(plan);
        else
            return ResponseEntity.badRequest().build();
    }

    @GetMapping(value = "/version")
    public ResponseEntity<String> getVersion() {
        return ResponseEntity.ok("version-1.0");
    }
}
