package org.example.library.models;


import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;

import java.util.Set;

@Entity
public class Genre extends NamedEntity{

    @ManyToMany(targetEntity = Book.class)
    private Set<Book> books;

    protected Genre() {}
}
