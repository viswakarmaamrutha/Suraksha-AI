
package suraksha_backend.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import suraksha_backend.service.ComplaintService;

@RestController
@RequestMapping("/api/complaints/statistics")
@CrossOrigin
public class StatisticsController {

    private final ComplaintService service;

    public StatisticsController(ComplaintService service) {
        this.service = service;
    }

    @GetMapping("/total-count")
    public long totalCount() {
        return service.getTotalCount();
    }

    @GetMapping("/most-reported-crime")
    public String mostReportedCrime() {
        return service.getMostReportedCrime();
    }

    @GetMapping("/crime-types")
    public List<Object[]> crimeTypes() {
        return service.getCrimeTypes();
    }

    @GetMapping("/locations")
    public List<Object[]> locations() {
        return service.getLocations();
    }
}
