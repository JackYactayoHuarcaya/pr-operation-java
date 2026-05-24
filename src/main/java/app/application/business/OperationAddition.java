package app.application.business;

import app.application.OperationAdditionUseCase;
import app.application.model.OperationAdditionCommand;
import app.application.provider.OperationService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class OperationAddition implements OperationAdditionUseCase {
    @Inject
    OperationService operationService;
    public Number execute (OperationAdditionCommand command) {
       return operationService.addition(command);
    }
}
