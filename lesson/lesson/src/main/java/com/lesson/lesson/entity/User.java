@Entity
@Table(name = "users")
@Getter
@Setter
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(mappedBy = "user")
    private UserCredentials credentials;

    @OneToOne(mappedBy = "user")
    private UserPersonalData personalData;

    @OneToOne(mappedBy = "user")
    private UserStatus status;

}
