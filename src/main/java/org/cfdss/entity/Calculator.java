package org.cfdss.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Getter
@Entity
@Table(name="calculators")
public class Calculator {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int buildId;
    private String cpu;
    private String motherboard;
    private String ram;
    private String storage;
}
