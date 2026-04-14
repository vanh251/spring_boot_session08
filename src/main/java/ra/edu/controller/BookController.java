package ra.edu.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.edu.dto.BookCreateDTO;
import ra.edu.dto.BookUpdateStockDTO;
import ra.edu.entity.Book;
import ra.edu.service.BookService;

import java.io.IOException;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;

    @PostMapping
    public ResponseEntity<Book> create(@ModelAttribute BookCreateDTO dto) throws IOException {
        return ResponseEntity.status(201).body(bookService.createBook(dto));
    }

    @PatchMapping("/update/{id}")
    public ResponseEntity<String> updateStock(
            @PathVariable Long id,
            @Valid @RequestBody BookUpdateStockDTO dto
    ) {
        bookService.updateStock(id, dto);
        return ResponseEntity.ok("Book stock updated successfully");
    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> get(@PathVariable Long id) {
        return ResponseEntity.ok(bookService.getById(id));
    }
}
