package mss.msaccount_se184069.pojos;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "system_accounts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SystemAccounts {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "account_id")
    private int id;

    @Column(name = "username")
    private String username;

    @Column(name = "email")
    private String email;

    @Column(name = "password")
    private String password;

    @Column(name = "role")
    private int role;

    @Column(name = "is_active")
    private boolean isActive;

    public SystemAccounts(String adminsys, String mail, String s, int i, boolean b) {
        this.username = adminsys;
        this.email = mail;
        this.password = s;
        this.role = i;
        this.isActive = b;
    }
}
