package ra.edu.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ra.edu.entity.Book;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
}
