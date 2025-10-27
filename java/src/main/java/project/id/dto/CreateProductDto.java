package project.id.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author pi
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateProductDto {
    private String productId;
    private Long qty;
    private String prosess;
}
