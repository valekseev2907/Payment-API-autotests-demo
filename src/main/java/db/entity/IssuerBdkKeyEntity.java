package db.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "issuer_bdk_key")
public class IssuerBdkKeyEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "acquirer_id", nullable = false)
    private Integer acquirerId;

    @Column(name = "bdk_lmk", length = 32, nullable = false)
    private String bdkLmk;

    @Column(name = "bdk_lmk_kcv", length = 6, nullable = false)
    private String bdkLmkKcv;

    @Column(name = "start_date", nullable = false)
    private LocalDateTime startDateTime;

    @Column(name = "expiration_date", nullable = false)
    private LocalDateTime expirationDateTime;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;
}
