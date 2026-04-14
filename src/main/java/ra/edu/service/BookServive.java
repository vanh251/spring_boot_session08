package ra.edu.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ra.edu.dto.BookCreateDTO;
import ra.edu.dto.BookUpdateStockDTO;
import ra.edu.entity.Book;
import ra.edu.repository.BookRepository;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;

    private final String UPLOAD_DIR = "uploads/";

    public Book createBook(BookCreateDTO dto) throws IOException {

        String fileName = UUID.randomUUID() + "_" + dto.getCoverImage().getOriginalFilename();

        Path path = Paths.get(UPLOAD_DIR + fileName);
        Files.createDirectories(path.getParent());
        Files.write(path, dto.getCoverImage().getBytes());

        Book book = new Book();
        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor());
        book.setStock(dto.getStock());
        book.setCoverUrl(path.toString());

        return bookRepository.save(book);
    }

    public Book updateStock(Long id, BookUpdateStockDTO dto) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book with id " + id + " not found"));

        book.setStock(dto.getStock());
        return bookRepository.save(book);
    }

    public Book getById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book with id " + id + " not found"));
    }
}
