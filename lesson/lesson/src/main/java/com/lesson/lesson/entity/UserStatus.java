@Entity
@Table(name = "user_status")
@Getter
@Setter
public class UserStatus {

    @Id
    private Long userId;

    @OneToOne
    @MapsId
    @JoinColumn(name = "user_id")
    private User user;

    private Boolean enabled;

    private LocalDateTime createdAt;

    private LocalDateTime deletedAt;

}
