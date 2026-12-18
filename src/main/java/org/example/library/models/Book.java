package org.example.library.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;

import java.util.Set;

@Entity
public class Book extends NamedEntity {

    private String summary;

    @ManyToOne
    private Author author;

    @Column(columnDefinition = "CHAR(13)")
    private String isbn;

    @ManyToMany(targetEntity = Genre.class)
    private Set<Genre> genres;


    protected Book() {
    }

}
