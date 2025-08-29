package StudentLearn.com.example.StudentLearn.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;



/**
 * This class represents a Student in our system.
 *
 * In databases → we work with tables (rows & columns).
 * In Java → we work with classes & objects.
 *
 * @Entity bridges this gap by telling Hibernate:
 * "Please create a table in DB that matches this class".
 */
//Creates the hibernate without us Using H2
@Entity
public class Student {
    /**
     * @Id → Marks the primary key column in the table.
     * @GeneratedValue → Tells Hibernate to auto-generate values for this field.
     * GenerationType.IDENTITY → Database will handle auto-increment (1, 2, 3…).
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Primary Key column (BIGINT AUTO_INCREMENT)
    private String name;
    private String email;
    private String course;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }
}
