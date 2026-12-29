package info.stepanoff.trsis.samples.db.dao;

import info.stepanoff.trsis.samples.db.model.SchoolHistory;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author Pavel
 */
@Transactional(readOnly = true)
public interface SchoolHistoryRepository extends JpaRepository<SchoolHistory, Integer> {             
    
         //Optional<List<SchoolHistory>> findAllById(Integer id);
                
         List<SchoolHistory> findBySchoolId(Integer schoolid);
}
