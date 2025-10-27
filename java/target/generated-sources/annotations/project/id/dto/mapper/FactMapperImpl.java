package project.id.dto.mapper;

import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import project.id.dto.CreateProductDto;
import project.id.model.Finished;
import project.id.model.Wip;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-09-21T16:18:05+0700",
    comments = "version: 1.5.3.Final, compiler: javac, environment: Java 20.0.2 (Oracle Corporation)"
)
@Component
public class FactMapperImpl implements FactMapper {

    @Override
    public CreateProductDto toDtoStart(Wip entity) {
        if ( entity == null ) {
            return null;
        }

        CreateProductDto createProductDto = new CreateProductDto();

        createProductDto.setProductId( entity.getProductId() );
        createProductDto.setQty( entity.getQty() );
        createProductDto.setProsess( entity.getProsess() );

        return createProductDto;
    }

    @Override
    public Wip toEntityStart(CreateProductDto dto) {
        if ( dto == null ) {
            return null;
        }

        Wip wip = new Wip();

        wip.setProductId( dto.getProductId() );
        wip.setQty( dto.getQty() );
        wip.setProsess( dto.getProsess() );

        return wip;
    }

    @Override
    public CreateProductDto toDtoFinished(Finished entity) {
        if ( entity == null ) {
            return null;
        }

        CreateProductDto createProductDto = new CreateProductDto();

        createProductDto.setProductId( entity.getProductId() );
        createProductDto.setQty( entity.getQty() );

        return createProductDto;
    }

    @Override
    public Finished toEntityFinished(CreateProductDto dto) {
        if ( dto == null ) {
            return null;
        }

        Finished finished = new Finished();

        finished.setProductId( dto.getProductId() );
        finished.setQty( dto.getQty() );

        return finished;
    }
}
