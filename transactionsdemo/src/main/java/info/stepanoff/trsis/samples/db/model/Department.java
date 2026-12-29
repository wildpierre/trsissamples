package info.stepanoff.trsis.samples.db.model;

import java.io.Serializable;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

/**
 *
 * @author Pavel
 */
@Entity
@Table(name = "Dept")
@Data
public class Department implements Serializable {

    public Department() {
    }

    public Department(Integer school, String number, String name) {
        this.school = school;
        this.number = number;
        this.name = name;

    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "dept_id")
    private Integer id;

    @Column(name = "dept_number")
    private String number;
    
    @Column(name = "dept_name")
    private String name;
    
    @Column(name = "dept_school_id")
    private Integer school;

}
