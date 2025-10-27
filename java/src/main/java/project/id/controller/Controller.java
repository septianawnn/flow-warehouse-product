package project.id.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import project.id.dto.CreateProductDto;
import project.id.dto.OutputDto;
import project.id.service.ProductionService;
import project.id.util.ApiResponse;

/**
 * @author pi
 */
@RestController
@RequestMapping
public class Controller {
    @Autowired ProductionService service;

    @GetMapping("/warehouse/{type}")
    public ResponseEntity<?> getWarehouse (@PathVariable String type){
        OutputDto.WarehouseDto result = service.getWarehouseType(type);
        return new ResponseEntity<>(new ApiResponse<>("200", "Success", result), HttpStatus.OK);
    }

    @PostMapping("/production/start")
    public ResponseEntity<?> startProduction (@RequestBody CreateProductDto input){
        CreateProductDto result = service.startProduction(input);
        return new ResponseEntity<>(new ApiResponse<>("200", "Success", result), HttpStatus.OK);
    }

    @PostMapping("/production/finish")
    public ResponseEntity<?> finishProduction (@RequestBody CreateProductDto input){
        service.finishProduction(input);
        return new ResponseEntity<>(new ApiResponse<>("200", "Success", "product successfully added in the finished goods warehouse."), HttpStatus.OK);
    }

    @GetMapping("/production/calc/{productId}")
    public ResponseEntity<?> calculation (@PathVariable String productId,
                                           @RequestParam Long qty){
        OutputDto.Calculation result = service.calculation(productId, qty);
        return new ResponseEntity<>(new ApiResponse<>("200", "Success", result), HttpStatus.OK);
    }

    @GetMapping("/monitoring")
    public ResponseEntity<?> monitoring (){
        OutputDto result = service.monitoringSummary();
        return new ResponseEntity<>(new ApiResponse<>("200", "Success", result), HttpStatus.OK);
    }
}
