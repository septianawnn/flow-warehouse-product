package project.id.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author pi
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class OutputDto {
    private List<RawDto> rawmaterials;
    private List<WipDto> warehouseProsess;
    private List<FinishedDto> finishedGood;

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class WarehouseDto{
        private String warehouse;
        private List<Stock> stocks;
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static class Stock{
        private String productId;
        private String rawId;
        private String prosess;
        private Long qty;
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class RawDto{
        private String material;
        private Long qty;
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class WipDto{
        private String productId;
        private String prosess;
        private Long qty;
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class FinishedDto{
        private String product;
        private Long qty;
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Calculation{
        private String productId;
        private Long qty;
        private Long estimatedTimeMinutes;
        private CalculationProsess processBreakdown;
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class CalculationProsess{
        private Long cutting;
        private Long sawing;
        private Long finishing;
    }
}
