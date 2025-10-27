package project.id.dto.mapper;

import org.mapstruct.Mapper;
import project.id.dto.CreateProductDto;
import project.id.model.Finished;
import project.id.model.Wip;

/**
 * @author pi
 */
@Mapper(componentModel = "spring")
public interface FactMapper {
    CreateProductDto toDtoStart (Wip entity);
    Wip toEntityStart (CreateProductDto dto);

    CreateProductDto toDtoFinished (Finished entity);
    Finished toEntityFinished (CreateProductDto dto);
}
