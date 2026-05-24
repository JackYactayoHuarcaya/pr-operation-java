package app.infrastructure.mapper;

import app.application.model.OperationSubtractionCommand;
import app.infrastructure.model.SubtractionParam;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "cdi")
public interface SubtractionMapper {
    @Mapping(source = "a", target = "numberOne")
    @Mapping(source = "b", target = "numberTwo")
    OperationSubtractionCommand toCommand(SubtractionParam subtractionParam);
}
