package com.RentalBook.RentalBook.model;


import com.RentalBook.RentalBook.model.enums.ClassName;
import com.RentalBook.RentalBook.model.enums.Stream;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;


@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "classroom_tb")
public class Classroom extends Trails{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "classroom_id")
    private Long id;

    @Enumerated(EnumType.STRING) // Use STRING not ORDINAL
    @Column(name = "class_name")
    private ClassName class_name;

    @Enumerated(EnumType.STRING)
    @Column(name = "stream")
    private Stream stream;

    @ManyToOne
    @JoinColumn(name = "school_id")
    @OnDelete(action = OnDeleteAction.CASCADE)
    private School school;

    // Constructor for creating new classrooms
    public Classroom(ClassName class_name, Stream stream) {
        this.class_name = class_name;
        this.stream = stream;
    }


}
