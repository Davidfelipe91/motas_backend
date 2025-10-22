    package com.dbc.motas.persistence.entity;

    import jakarta.persistence.*;
    import lombok.Getter;
    import lombok.NoArgsConstructor;
    import lombok.Setter;
    import org.springframework.data.annotation.CreatedDate;
    import org.springframework.data.annotation.LastModifiedDate;
    import org.springframework.data.jpa.domain.support.AuditingEntityListener;

    import java.time.LocalDateTime;
    import java.util.List;

    @Entity
    @Table(name = "pets")
    @Getter
    @Setter
    @NoArgsConstructor
    public class PetEntity {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "id")
        private Integer id;

        @Column(name = "name", nullable = false)
        private String name;

        @Column(name = "age", nullable = false)
        private Integer age;

        @Column(name = "species", nullable = false)
        private String species;

        @Column(name = "breed", nullable = false)
        private String breed;

        @OneToMany(mappedBy = "pet", cascade = CascadeType.ALL)
        private List<MedicalCareEntity> medicalCares;

        @OneToOne(mappedBy = "pet", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
        private MedicalRecordEntity medicalRecord;
    }
