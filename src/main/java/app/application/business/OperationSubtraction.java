package app.application.business;

import app.application.OperationSubtractionUseCase;
import app.application.model.OperationSubtractionCommand;
import app.application.provider.OperationService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class OperationSubtraction implements OperationSubtractionUseCase {
    @Inject
    OperationService operationService;
    @Override
    public Number execute(OperationSubtractionCommand command) {
        return operationService.subtraction(command);
    }
}
