package project.id.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import project.id.dto.BOMDto;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;

/**
 * @author pi
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@IdClass(BOMDto.class)
@Entity(name = "bill_of_materials")
public class BOM {
    @Id
    @Column(name = "product_id")
    private String productId;

    @Id
    @Column(name = "raw_id")
    private String rawId;

    @Column(name = "required_qty")
    private Long rquiredQty;
}
