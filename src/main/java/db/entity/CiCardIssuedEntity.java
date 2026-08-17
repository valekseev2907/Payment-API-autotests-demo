package db.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "ci_card_issued")
public class CiCardIssuedEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "issuer_id")
    private Integer issuerId;

    @Column(name = "filial_id")
    private Integer filialId;

    @Column(name = "cardnum")
    private Long carNum;

    @Column(name = "psn")
    private Integer psn;

    @Column(name = "status")
    private Integer status;

    @Column(name = "start_date")
    private LocalDateTime startDate;

    @Column(name = "exp_date")
    private LocalDateTime expDate;

    @Column(name = "id_ci_iss_master_key")
    private Integer idCiIssMasterKey;

    @Column(name = "ts")
    private LocalDateTime ts;

    public CiCardIssuedEntity() {
    }
}