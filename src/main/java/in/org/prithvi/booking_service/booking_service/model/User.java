package in.org.prithvi.booking_service.booking_service.model;


import in.org.prithvi.booking_service.booking_service.util.Role;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Builder
@Data
@Table(name="User")
@AllArgsConstructor
@NoArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String username;

    private String password;

    @Enumerated(EnumType.STRING)
    private Role role;


    private boolean enabled = true;


}
