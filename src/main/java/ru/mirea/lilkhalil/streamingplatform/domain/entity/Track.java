package ru.mirea.lilkhalil.streamingplatform.domain.entity;


import jakarta.persistence.*;
import lombok.Data;

import java.time.OffsetDateTime;

@Entity
@Table(name = "tracks")
@Data
public class Track {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String artist;

    private String album;

    @Column(nullable = false)
    private Integer duration;

    @Column(nullable = false, unique = true)
    private String objectId;

    @Column(nullable = false)
    private String fileFormat;

    @Column(nullable = false)
    private OffsetDateTime createdAt;
}
