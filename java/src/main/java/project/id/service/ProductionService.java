package project.id.service;

import org.hibernate.StaleStateException;
import org.hibernate.dialect.lock.OptimisticEntityLockException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import project.id.dto.CreateProductDto;
import project.id.dto.OutputDto;
import project.id.dto.mapper.FactMapper;
import project.id.model.BOM;
import project.id.model.Finished;
import project.id.model.Raw;
import project.id.model.Wip;
import project.id.repository.BomRepository;
import project.id.repository.FinishedRepository;
import project.id.repository.RawRepository;
import project.id.repository.WipRepository;

import javax.persistence.OptimisticLockException;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author pi
 */
@Service
public class ProductionService {
    @Autowired RawRepository rawRepository;
    @Autowired WipRepository wipRepository;
    @Autowired FinishedRepository finishedRepository;
    @Autowired BomRepository bomRepository;
    @Autowired FactMapper mapper;

    // get warehouse by type
    public OutputDto.WarehouseDto getWarehouseType (String type){
        if ("raw".equalsIgnoreCase(type)){
            List<OutputDto.Stock> datas = rawRepository.findAll().stream()
                    .map(r -> {
                        var dto = new OutputDto.Stock();
                        dto.setRawId(r.getRawId());
                        dto.setQty(r.getQty());
                        return dto;
                    })
                    .collect(Collectors.toList());

            var r = new OutputDto.WarehouseDto();
            r.setWarehouse(type);
            r.setStocks(datas);
            return r;
        }else if ("wip".equalsIgnoreCase(type)){
            List<OutputDto.Stock> datas = wipRepository.findAll().stream()
                    .map(w -> {
                        var dto = new OutputDto.Stock();
                        dto.setProductId(w.getProductId());
                        dto.setProsess(w.getProsess());
                        dto.setQty(w.getQty());
                        return dto;
                    })
                    .collect(Collectors.toList());

            var w = new OutputDto.WarehouseDto();
            w.setWarehouse(type);
            w.setStocks(datas);
            return w;
        } else if ("finished".equalsIgnoreCase(type)) {
            List<OutputDto.Stock> datas = finishedRepository.findAll().stream()
                    .map(f -> {
                        var dto = new OutputDto.Stock();
                        dto.setProductId(f.getProductId());
                        dto.setQty(f.getQty());
                        return dto;
                    })
                    .collect(Collectors.toList());

            var f = new OutputDto.WarehouseDto();
            f.setWarehouse(type);
            f.setStocks(datas);
            return f;
        }else {
            throw new IllegalArgumentException("type does not exist.");
        }
    }

    // start production
    @Transactional
    public CreateProductDto startProduction (CreateProductDto input){
        try {
            Wip saved = null;

            if ("cutting".equalsIgnoreCase(input.getProsess())) {
                List<BOM> bomData = bomRepository.findAllByProductId(input.getProductId());

                for (BOM b : bomData) {
                    Raw raw = rawRepository.findByRawId(b.getRawId());
                    if (raw == null) {
                        throw new IllegalArgumentException("Raw material tidak ada.");
                    }

                    Long reqiured = b.getRquiredQty() * input.getQty();
                    if (raw.getQty() < reqiured) {
                        throw new IllegalArgumentException("Stok material tidak cukup untuk " + raw.getName());
                    }

                    raw.setQty(raw.getQty() - reqiured);
                    rawRepository.save(raw);
                }
                // create cutting
                Wip cutting = wipRepository.findByProductIdAndProsess(input.getProductId(), "cutting");
                if (cutting == null) {
                    cutting = new Wip();
                    cutting.setProductId(input.getProductId());
                    cutting.setProsess("cutting");
                    cutting.setQty(0L);
                }

                cutting.setQty(cutting.getQty() + input.getQty());
                saved = wipRepository.save(cutting);
            } else if ("sawing".equalsIgnoreCase(input.getProsess())) {
                Wip cutting = wipRepository.findByProductIdAndProsess(input.getProductId(), "cutting");
                if (cutting == null || cutting.getQty() == 0) {
                    throw new IllegalArgumentException("Belum ada stok cutting.");
                }
                if (cutting.getQty() < input.getQty()) {
                    throw new IllegalArgumentException("Stok cutting tidak cukup.");
                }
                cutting.setQty(cutting.getQty() - input.getQty());
                saved = wipRepository.save(cutting);

                // create sawing
                Wip sawing = wipRepository.findByProductIdAndProsess(input.getProductId(), "sawing");
                if (sawing == null) {
                    sawing = new Wip();
                    sawing.setProductId(input.getProductId());
                    sawing.setProsess("sawing");
                    sawing.setQty(0L);
                }

                sawing.setQty(sawing.getQty() + input.getQty());
                saved = wipRepository.save(sawing);
            } else if ("finishing".equalsIgnoreCase(input.getProsess())) {
                Wip sawing = wipRepository.findByProductIdAndProsess(input.getProductId(), "sawing");
                if (sawing == null || sawing.getQty() == 0) {
                    throw new IllegalArgumentException("Belum ada stok sawing.");
                }
                if (sawing.getQty() < input.getQty()) {
                    throw new IllegalArgumentException("Stok sawing tidak cukup.");
                }
                sawing.setQty(sawing.getQty() - input.getQty());
                saved = wipRepository.save(sawing);

                // create finishing
                Wip finishing = wipRepository.findByProductIdAndProsess(input.getProductId(), "finishing");
                if (finishing == null) {
                    finishing = new Wip();
                    finishing.setProductId(input.getProductId());
                    finishing.setProsess("finishing");
                    finishing.setQty(0L);
                }

                finishing.setQty(finishing.getQty() + input.getQty());
                saved = wipRepository.save(finishing);
            }
            return mapper.toDtoStart(saved);
        } catch (OptimisticLockException | StaleStateException e) {
            throw new OptimisticLockException("Update gagal, data sedang diubah orang lain. Silakan coba lagi.", e);
        }

    }

    // finish production
    @Transactional
    public void finishProduction (CreateProductDto input){
        try {
            if (!"finishing".equalsIgnoreCase(input.getProsess())){
                throw new IllegalArgumentException("Barang jadi hanya bisa dibuat pada proses finishing.");
            }

            Wip finishing = wipRepository.findByProductIdAndProsess(input.getProductId(), "finishing");
            if (finishing == null || finishing.getQty() == 0){
                throw new IllegalArgumentException("Belum ada stok finishing.");
            }
            if (finishing.getQty() < input.getQty()) {
                throw new IllegalArgumentException("Stok finishing tidak cukup.");
            }
            finishing.setQty(finishing.getQty() - input.getQty());
            wipRepository.save(finishing);


            Finished datas = finishedRepository.findByProductId(input.getProductId());
            if (datas == null){
                datas = new Finished();
                datas.setQty(input.getQty());
                datas.setProductId(input.getProductId());
                datas.setName(input.getProductId());
            }

            datas.setQty(datas.getQty() + input.getQty());
            finishedRepository.save(datas);
        }catch (OptimisticLockException e){
            throw new OptimisticLockException("Update gagal, data sedang diubah orang lain. Silakan coba lagi.");
        }
    }

    // calculation production (minutes)
    public OutputDto.Calculation calculation (String productId, Long qty){
        Long cutting = 2L;
        Long sawing = 3L;
        Long finishing = 5L;

        Wip wip = wipRepository.findByProductId(productId).get(0);
        if (wip == null){
            throw new IllegalArgumentException("Product " + productId + " tidak ada.");
        }

        if (qty == null || qty == 0L){
            throw new IllegalArgumentException("Quantity tidak diinputkan, waktu tidak bisa dihitung.");
        }

        var dto = new OutputDto.CalculationProsess();
        dto.setCutting(cutting * qty);
        dto.setSawing(sawing * qty);
        dto.setFinishing(finishing * qty);
        Long total = dto.getCutting() + dto.getSawing() + dto.getFinishing();

        var c = new OutputDto.Calculation();
        c.setProductId(productId);
        c.setQty(qty);
        c.setProcessBreakdown(dto);
        c.setEstimatedTimeMinutes(total);
        return c;
    }

    // monitoring
    public OutputDto monitoringSummary (){
        var datas = new OutputDto();

        List<OutputDto.RawDto> raw = rawRepository.findAll().stream().map(rData -> {
            var r = new OutputDto.RawDto();
            r.setMaterial(rData.getName());
            r.setQty(rData.getQty());
            return r;
        }).collect(Collectors.toList());

        List<OutputDto.WipDto> wip = wipRepository.findAll().stream().map(wData -> {
            var w = new OutputDto.WipDto();
            w.setProductId(wData.getProductId());
            w.setProsess(wData.getProsess());
            w.setQty(wData.getQty());
            return w;
        }).collect(Collectors.toList());

        List<OutputDto.FinishedDto> fin = finishedRepository.findAll().stream().map(fData -> {
            var f = new OutputDto.FinishedDto();
            f.setProduct(fData.getName());
            f.setQty(fData.getQty());
            return f;
        }).collect(Collectors.toList());

        datas.setRawmaterials(raw);
        datas.setWarehouseProsess(wip);
        datas.setFinishedGood(fin);
        return datas;
    }
}
