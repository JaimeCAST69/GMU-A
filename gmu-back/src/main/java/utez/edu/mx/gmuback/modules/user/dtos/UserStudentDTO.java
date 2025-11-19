package utez.edu.mx.gmuback.modules.user.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class UserStudentDTO {
    private String fullName;
    private String username;
    private String email;
}

