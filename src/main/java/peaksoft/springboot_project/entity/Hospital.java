package peaksoft.springboot_project.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Entity
@Table(name = "hospitals")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Hospital {

    @Id
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "hospital_gen"
    )
    @SequenceGenerator(
            name = "hospital_gen",
            sequenceName = "hospital_seq",
            allocationSize = 1
    )
    Long id;

    @Column(nullable = false)
    String name;

    @Column(nullable = false)
    String address;

    @OneToMany(mappedBy = "hospital", cascade = CascadeType.ALL)
    List<Doctor> doctors;

    @OneToMany(mappedBy = "hospital", cascade = CascadeType.ALL)
    List<Patient> patients;

    @OneToMany(mappedBy = "hospital", cascade = CascadeType.ALL)
    List<Department> departments;

    @OneToMany(mappedBy = "hospital", cascade = CascadeType.ALL)
    List<Appointment> appointments;

    public int getDoctorCount() {
        return doctors == null ? 0 : doctors.size();
    }

    public int getPatientCount() {
        return patients == null ? 0 : patients.size();
    }
}

