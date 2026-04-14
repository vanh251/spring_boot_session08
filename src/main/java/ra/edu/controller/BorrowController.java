package ra.edu.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ra.edu.dto.BorrowCreateDTO;
import ra.edu.entity.Borrow;
import ra.edu.repository.BorrowRepository;

@RestController
@RequestMapping("/api/borrows")
@RequiredArgsConstructor
public class BorrowController {

    private final BorrowRepository borrowRepository;

    @PostMapping
    public ResponseEntity<Borrow> create(@Valid @RequestBody BorrowCreateDTO dto) {

        Borrow borrow = new Borrow();
        borrow.setUsername(dto.getUsername());
        borrow.setBookId(dto.getBookId());

        return ResponseEntity.status(201).body(borrowRepository.save(borrow));
    }
}
