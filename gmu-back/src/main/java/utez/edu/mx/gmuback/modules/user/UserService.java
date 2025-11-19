package utez.edu.mx.gmuback.modules.user;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import utez.edu.mx.gmuback.utils.APIResponse;

@Service
@AllArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    @Transactional(readOnly = true)
    public ResponseEntity<APIResponse> findAll() { // no usages
        APIResponse body = new APIResponse(
                "Operación exitosa",
                userRepository.findAll(),
                HttpStatus.OK
        );

        return new ResponseEntity<>(body, body.getStatus());
    }

    @Transactional(readOnly = true)
    public ResponseEntity<APIResponse> findById(Long id) { // no usages
        APIResponse body = null;
        User found = userRepository.findById(id).orElse(null);

        if (found == null) {
            body = new APIResponse(
                    "El usuario no existe",
                    HttpStatus.NOT_FOUND,
                    true
            );
        } else {
            body = new APIResponse(
                    "Operación exitosa",
                    found,
                    HttpStatus.OK
            );
        }

        return new ResponseEntity<>(body, body.getStatus());
    }
}