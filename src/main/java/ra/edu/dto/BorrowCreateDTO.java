package ra.edu.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class BorrowCreateDTO {

    @NotBlank
    private String username;

    @ExistingBookId
    private Long bookId;
}
