package app.infrastructure.expose.web;

import app.application.business.OperationAddition;
import app.application.business.OperationSubtraction;
import app.application.model.OperationAdditionCommand;
import app.application.model.OperationSubtractionCommand;
import app.infrastructure.mapper.AdditionMapper;
import app.infrastructure.mapper.SubtractionMapper;
import app.infrastructure.model.AdditionParam;
import app.infrastructure.model.SubtractionParam;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;

@ApplicationScoped
@Path("/operation")
public class MyApp {

    @Inject
    OperationAddition  operationAddition;
    @Inject
    OperationSubtraction operationSubtraction;
    @Inject
    AdditionMapper additionMapper;
    @Inject
    SubtractionMapper subtractionMapper;

    @GET
    public Number addition(@BeanParam AdditionParam additionParam) {
        OperationAdditionCommand operationAdditionCommand = additionMapper.toCommand(additionParam);
        return operationAddition.execute(operationAdditionCommand);
    }
    @POST
    public Number subtraction(SubtractionParam  subtractionParam) {
        OperationSubtractionCommand operationSubtractionCommand= subtractionMapper.toCommand(subtractionParam);
        return operationSubtraction.execute(operationSubtractionCommand);
    }
}
