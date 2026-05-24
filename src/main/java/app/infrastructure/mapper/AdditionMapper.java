package app.infrastructure.mapper;

import app.application.model.OperationAdditionCommand;
import app.infrastructure.model.AdditionParam;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "cdi")
public interface AdditionMapper {
    @Mapping(source = "a", target = "numberOne")
    @Mapping(source = "b", target = "numberTwo")
    OperationAdditionCommand toCommand(AdditionParam additionParam);
}
