package org.example.library.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.validation.constraints.PastOrPresent;

import java.time.LocalDate;

@Entity
public class Author extends NamedEntity {
    @PastOrPresent(message = "Birth date cannot be in the future")
    @Column(name = "birth_date")
    private LocalDate birthDate;

    @PastOrPresent(message = "Death date cannot be in the future")
    @Column(name="death_date")
    private LocalDate deathDate;

    protected Author() {

    }



    public LocalDate getBirthDate() {
        return this.birthDate;
    }
    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
        validateDates();
    }
    public LocalDate getDeathDate() {
        return deathDate;
    }

    public void setDeathDate(LocalDate deathDate) {
        this.deathDate = deathDate;
        validateDates();
    }

    private void validateDates() {
     if (this.birthDate != null && this.deathDate != null && this.deathDate.isBefore(this.birthDate)) {
         throw new IllegalArgumentException("Birth date cannot be in the future");
     }
    }


}
