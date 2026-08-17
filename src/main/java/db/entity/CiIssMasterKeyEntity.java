package db.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "ci_iss_master_key")
public class CiIssMasterKeyEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "issuer_id")
    private Integer issuerId;

    @Column(name = "filial_id")
    private Integer filialId;

    @Column(name = "key_id")
    private Integer keyId;

    @Column(name = "derivation_date")
    private LocalDateTime derivationDate;

    @Column(name = "expiration_date")
    private LocalDateTime expirationDate;

    @Column(name = "ac_imk_lmk", length = 32)
    private String acImkLmk;

    @Column(name = "cg_imk_lmk", length = 32)
    private String cgImkLmk;

    @Column(name = "enc_imk_lmk", length = 32)
    private String encImkLmk;

    @Column(name = "ac_imk_kcv", length = 6)
    private String acImkKcv;

    @Column(name = "cg_imk_kcv", length = 6)
    private String cgImkKcv;

    @Column(name = "enc_imk_kcv", length = 6)
    private String encImkKcv;

    @Column(name = "ts")
    private LocalDateTime ts;

    @Column(name = "zpk_as_lmk", length = 32)
    private String zpkAsImk;

    @Column(name = "zpk_as_kcv", length = 6)
    private String zpkAsKcv;

    public CiIssMasterKeyEntity() {
    }
}
