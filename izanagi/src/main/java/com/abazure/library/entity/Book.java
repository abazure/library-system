package com.abazure.library.entity;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@Entity
@Table(name = "books")
@AllArgsConstructor
@NoArgsConstructor
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String author;
    @Enumerated(EnumType.STRING)
    private BookStatus status;

    public enum  BookStatus {
        AVAILABLE,
        BORROWED;

        @JsonCreator
        public static  BookStatus from(String status) {
            return BookStatus.valueOf(status.trim().toUpperCase());
        }

        @JsonValue
        public String toValue() {
            return name();
        }
    }
}