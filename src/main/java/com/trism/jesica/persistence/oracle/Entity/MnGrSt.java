package com.trism.jesica.persistence.oracle.Entity;

import lombok.*;
import lombok.experimental.Accessors;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

import javax.persistence.*;

/**
 * 가맹점 (MN_GR_ST)
 */
@Entity
@Table(name = "MN_GR_ST")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Accessors(chain = true)
@Getter
@ToString
@DynamicInsert
@DynamicUpdate
public class MnGrSt {

    /**
     * 가맹점_코드
     */
    @Id
    @Column(name = "ST_CODE", nullable = false)
    private String stCode;

    /**
     * 데이터_상태 (1: 정상)
     */
    @Column(name = "DATA_STATUS")
    private String dataStatus;
}
