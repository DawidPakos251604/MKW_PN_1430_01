package pl.library.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "professor")
public class Professor extends Borrower {
}
