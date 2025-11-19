package utez.edu.mx.gmuback.modules.role;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public enum Role {
    ADMIN("ROLE_ADMIN"),
    STUDENT("ROLE_STUDENT");
    @Getter
    private final String name;

}
