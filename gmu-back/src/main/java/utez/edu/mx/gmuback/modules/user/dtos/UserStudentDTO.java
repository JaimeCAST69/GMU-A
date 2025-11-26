package utez.edu.mx.gmuback.modules.user.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class UserStudentDTO {
    private String fullame;
    private String username;
    private String email;
}

