
package suraksha_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import suraksha_backend.entity.Complaint;
import java.util.List;

public interface ComplaintRepository extends JpaRepository<Complaint, Long> {

    @Query("SELECT c.crimeType, COUNT(c) FROM Complaint c GROUP BY c.crimeType")
    List<Object[]> countByCrimeType();

    @Query("SELECT c.location, COUNT(c) FROM Complaint c GROUP BY c.location")
    List<Object[]> countByLocation();

    @Query("SELECT c.crimeType FROM Complaint c GROUP BY c.crimeType ORDER BY COUNT(c) DESC")
    List<String> findMostReportedCrime();
}
