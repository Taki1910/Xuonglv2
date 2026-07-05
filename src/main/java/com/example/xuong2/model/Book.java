package com.example.xuong2.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "Books")
public class Book {
    @Id
    @Column(name = "book_id", nullable = false, length = 6)
    @NotBlank(message = "TRƯỜNG NÀY KHÔNG ĐƯỢC ĐỂ TRỐNG")
    @Pattern(
            regexp = "^(BU|MC|PC|PS|TC)\\d{4}$",
            message = "Book ID phải có dạng BU1032, MC1234,..."
    )
    private String bookId;

    @Column(name = "title", nullable = false, length = 80)
    @NotBlank(message = "TRƯỜNG NÀY KHÔNG ĐƯỢC ĐỂ TRỐNG")
    private String title;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pub_id")
    @NotNull(message = "Vui lòng chọn nhà xuất bản")
    private Publisher pub;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "au_id", nullable = false)
    @NotNull(message = "Vui lòng chọn tác giả")
    private Author au;

    @Column(name = "notes", length = 200)
    @NotBlank(message = "TRƯỜNG NÀY KHÔNG ĐƯỢC ĐỂ TRỐNG")
    private String notes;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "username")
    private User username;


}