package db.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "acquirer_zpk_key")
public class AcquirerZpkKeyEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "issuer_id")
    private Integer issuerId;

    @Column(name = "zpk_lmk", length = 32)
    private String zpkLmk;

    @Column(name = "zpk_lmk_kcv", length = 6)
    private String zpkLmkKcv;

    @Column(name = "start_date")
    private LocalDateTime startDateTime;

    @Column(name = "expiration_date")
    private LocalDateTime expirationDateTime;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;
}
