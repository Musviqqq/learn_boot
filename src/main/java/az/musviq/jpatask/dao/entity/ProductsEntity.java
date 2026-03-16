package az.musviq.jpatask.dao.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name="products")
@Getter
@Setter
@ToString
@Builder
@RequiredArgsConstructor
@AllArgsConstructor
public class ProductsEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false,length=65)
    private String name;

    @Column(nullable = false,precision = 16,scale=2 )
    private BigDecimal price;

    @Column(name = "quantity")
    private int quantity;

    @CreationTimestamp
    @Column(name="created_at")
    private LocalDateTime createdAt;



}
