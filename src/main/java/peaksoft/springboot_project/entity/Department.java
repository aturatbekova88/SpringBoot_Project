package peaksoft.springboot_project.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Entity
@Table(
        name = "departments",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"name", "hospital_id"})
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Department {

    @Id
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "department_gen"
    )
    @SequenceGenerator(
            name = "department_gen",
            sequenceName = "department_seq",
            allocationSize = 1
    )
    Long id;

    @Column(nullable = false)
    String name;

    @OneToMany(mappedBy = "department", cascade = CascadeType.ALL)
    List<Doctor> doctors;

    @ManyToOne(optional = false)
    @JoinColumn(name = "hospital_id")
    Hospital hospital;
}

