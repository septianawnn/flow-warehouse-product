package project.id.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * @author pi
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BOMDto implements Serializable {
    private String productId;
    private String rawId;
    private Long rquiredQty;
}
