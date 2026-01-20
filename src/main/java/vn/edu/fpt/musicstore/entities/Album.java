package vn.edu.fpt.musicstore.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "Album")
public class Album {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int albumId;

    private String title;

    @ManyToOne
    private Artist aritst;


}
